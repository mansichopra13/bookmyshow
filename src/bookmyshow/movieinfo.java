/*
// DBHandler.java - Movie Creation Methods


public void insertTblmovies(HttpServletRequest request, HttpServletResponse response, String moviename, String star,
        java.sql.Date startDate, java.sql.Date endDate,
        String slot912_db, String slot1215_db, String slot1518_db, String slot1821_db,
        Long goldprice, Long silverprice, String imagename, String language, String categoriesStr) {
    
    try {
        SecurityCheck.adoSecCheck(request);
    } catch (Exception e1) {
        e1.printStackTrace();
    }
    
    Connection con = null;
    PreparedStatement stmt = null;
    PreparedStatement categoryStmt = null;
    int movieRows = 0;
    
    try {
        con = getDBCon();
        con.setAutoCommit(false);  // Enable transaction
        
        // Insert into tblmovies
        String sql = "INSERT INTO tblmovies(moviename,stars,startDate,endDate,slot912,slot1215,slot1518,slot1821,goldprice,silverprice,imagename,language,category) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
        stmt = con.prepareStatement(sql);
        
        stmt.setString(1, moviename);
        stmt.setString(2, star);
        stmt.setDate(3, startDate);
        stmt.setDate(4, endDate);
        stmt.setString(5, slot912_db);
        stmt.setString(6, slot1215_db);
        stmt.setString(7, slot1518_db);
        stmt.setString(8, slot1821_db);
        stmt.setLong(9, goldprice);
        stmt.setLong(10, silverprice);
        stmt.setString(11, imagename);
        stmt.setString(12, language);
        stmt.setString(13, categoriesStr);
        movieRows = stmt.executeUpdate();
        
        // Insert categories if provided
        if (movieRows > 0 && categoriesStr != null && !categoriesStr.trim().isEmpty()) {
            String[] categories = categoriesStr.split(",");
            categoryStmt = con.prepareStatement(
                "INSERT INTO tblmoviecategories (moviename, category) VALUES (?, ?)");
            
            for (String category : categories) {
                category = category.trim();
                if (!category.isEmpty()) {
                    categoryStmt.setString(1, moviename);
                    categoryStmt.setString(2, category);
                    categoryStmt.addBatch();
                }
            }
            categoryStmt.executeBatch();
        }
        
        // Initialize seats for this movie (ONLY during movie creation)
        if (movieRows > 0) {
            Boolean[] sarr = {
                Boolean.parseBoolean(slot912_db),
                Boolean.parseBoolean(slot1215_db),
                Boolean.parseBoolean(slot1518_db),
                Boolean.parseBoolean(slot1821_db)
            };
            String[] slotval = {"slot912", "slot1215", "slot1518", "slot1821"};
            
            // Call the method that ONLY initializes seats (no booking)
            initializeSeatsForMovie(con, moviename, startDate, endDate, sarr, slotval);
        }
        
        con.commit();  // Commit transaction
        
    } catch (Exception e) {
        if (con != null) {
            try {
                con.rollback();  // Rollback on error
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        e.printStackTrace();
    } finally {
        if (categoryStmt != null) { try { categoryStmt.close(); } catch (SQLException e) { e.printStackTrace(); } }
        if (stmt != null) { try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); } }
        if (con != null) { try { con.close(); } catch (SQLException e) { e.printStackTrace(); } }
    }
}

// Initialize seats during movie creation ONLY (no booking, no ticket creation)
private void initializeSeatsForMovie(Connection con, String moviename, 
        java.sql.Date startDate, java.sql.Date endDate, 
        Boolean[] sarr, String[] slotval) throws SQLException {
    
    PreparedStatement sstmt = null;
    
    try {
        LocalDate sDate = startDate.toLocalDate();
        LocalDate eDate = endDate.toLocalDate();
        long daysDifference = ChronoUnit.DAYS.between(sDate, eDate);
        
        int ttlgoldseats = 50;
        int ttlsilverseats = 50;
        
        sstmt = con.prepareStatement(
            "INSERT INTO tblseatsbooked(moviename, ttlgoldseats, ttlsilverseats, goldseatsbooked, silverseatsbooked, dateofshow, goldavailseats, silveravailseats, slotofshow) VALUES(?,?,?,?,?,?,?,?,?)");
        
        // Loop through each date
        LocalDate currentDate = sDate;
        for (int i = 0; i <= daysDifference; i++) {
            java.sql.Date showDate = java.sql.Date.valueOf(currentDate);
            
            // Loop through each slot
            for (int j = 0; j < sarr.length; j++) {
                if (sarr[j] == true) {
                    sstmt.setString(1, moviename);
                    sstmt.setInt(2, ttlgoldseats);
                    sstmt.setInt(3, ttlsilverseats);
                    sstmt.setString(4, "");  // No seats booked initially
                    sstmt.setString(5, "");  // No seats booked initially
                    sstmt.setDate(6, showDate);
                    sstmt.setInt(7, ttlgoldseats);  // All seats available
                    sstmt.setInt(8, ttlsilverseats);  // All seats available
                    sstmt.setString(9, slotval[j]);
                    
                    sstmt.addBatch();
                }
            }
            currentDate = currentDate.plusDays(1);
        }
        
        sstmt.executeBatch();
        
    } finally {
        if (sstmt != null) {
            sstmt.close();
        }
    }
}

// ========================================
// User Booking Method - Update tblseatsbooked + Insert into tblticket
// ========================================

public void updateTblSeats(HttpServletRequest request, String moviename_seat, String goldSeatsStr, String silverSeatsStr, 
        java.sql.Date dateofshow, String[] slotval) throws ServletException, IOException, SQLException {
    
    try {
        SecurityCheck.udoSecCheck(request);
    } catch (Exception e1) {
        e1.printStackTrace();
    }
    
    Connection con = null;
    PreparedStatement updatestmt = null;
    PreparedStatement updateticstmt = null;
    ResultSet rs = null;
    PreparedStatement selectStmt = null;
    int results = 0;
    int ticresults = 0;
    
    HttpSession ssnuser = request.getSession(false);
    if (ssnuser == null) {
        throw new ServletException("User session not found");
    }
    
    // Calculate counts from comma-separated strings
    int goldcount = 0;
    int silvercount = 0;
    
    if (goldSeatsStr != null && !goldSeatsStr.isEmpty()) {
        String[] splitgold = goldSeatsStr.split(",");
        goldcount = splitgold.length;
    }
    
    if (silverSeatsStr != null && !silverSeatsStr.isEmpty()) {
        String[] splitsilver = silverSeatsStr.split(",");
        silvercount = splitsilver.length;
    }
    
    try {
        con = getDBCon();
        con.setAutoCommit(false);  // Start transaction
        
        for (String slot : slotval) {
            // Get current seat booking status with row lock
            selectStmt = con.prepareStatement(
                "SELECT goldseatsbooked, silverseatsbooked, goldavailseats, silveravailseats FROM tblseatsbooked WHERE moviename=? AND dateofshow=? AND slotofshow=? FOR UPDATE");
            selectStmt.setString(1, moviename_seat);
            selectStmt.setDate(2, dateofshow);
            selectStmt.setString(3, slot);
            rs = selectStmt.executeQuery();
            
            if (!rs.next()) {
                throw new SQLException("Show not found for the given date and slot");
            }
            
            String existingGoldSeats = rs.getString("goldseatsbooked");
            String existingSilverSeats = rs.getString("silverseatsbooked");
            int currentGoldAvail = rs.getInt("goldavailseats");
            int currentSilverAvail = rs.getInt("silveravailseats");
            
            // Check availability
            if (goldcount > currentGoldAvail || silvercount > currentSilverAvail) {
                throw new SQLException("Not enough seats available");
            }
            
            // Append new seats to existing ones
            String newGoldSeats = existingGoldSeats;
            if (goldSeatsStr != null && !goldSeatsStr.isEmpty()) {
                newGoldSeats = existingGoldSeats.isEmpty() ? goldSeatsStr : existingGoldSeats + "," + goldSeatsStr;
            }
            
            String newSilverSeats = existingSilverSeats;
            if (silverSeatsStr != null && !silverSeatsStr.isEmpty()) {
                newSilverSeats = existingSilverSeats.isEmpty() ? silverSeatsStr : existingSilverSeats + "," + silverSeatsStr;
            }
            
            int newGoldAvail = currentGoldAvail - goldcount;
            int newSilverAvail = currentSilverAvail - silvercount;
            
            // Close ResultSet before update
            rs.close();
            selectStmt.close();
            
            // Update tblseatsbooked
            updatestmt = con.prepareStatement(
                "UPDATE tblseatsbooked SET goldseatsbooked=?, silverseatsbooked=?, goldavailseats=?, silveravailseats=? WHERE moviename=? AND dateofshow=? AND slotofshow=?");
            
            updatestmt.setString(1, newGoldSeats);
            updatestmt.setString(2, newSilverSeats);
            updatestmt.setInt(3, newGoldAvail);
            updatestmt.setInt(4, newSilverAvail);
            updatestmt.setString(5, moviename_seat);
            updatestmt.setDate(6, dateofshow);
            updatestmt.setString(7, slot);
            
            results = updatestmt.executeUpdate();
            updatestmt.close();
            
            // Insert ticket after successful update
            if (results > 0) {
                String name = (String) ssnuser.getAttribute("fullname");
                Long contactinfo = (Long) ssnuser.getAttribute("contact");
                String mail = (String) ssnuser.getAttribute("em");
                Integer totalprice = (Integer) ssnuser.getAttribute("totalprice");
                
                if (name == null || contactinfo == null || mail == null || totalprice == null) {
                    throw new SQLException("User session data incomplete");
                }
                
                updateticstmt = con.prepareStatement(
                    "INSERT INTO tblticket(moviename, unm, mob, emailid, goldseatsbooked, silverseatsbooked, dateofshow, slots, totalprice) VALUES(?,?,?,?,?,?,?,?,?)");
                
                updateticstmt.setString(1, moviename_seat);
                updateticstmt.setString(2, name);
                updateticstmt.setLong(3, contactinfo);
                updateticstmt.setString(4, mail);
                updateticstmt.setString(5, goldSeatsStr != null ? goldSeatsStr : "");
                updateticstmt.setString(6, silverSeatsStr != null ? silverSeatsStr : "");
                updateticstmt.setDate(7, dateofshow);
                updateticstmt.setString(8, slot);
                updateticstmt.setInt(9, totalprice);
                
                ticresults = updateticstmt.executeUpdate();
                updateticstmt.close();
            }
        }
        
        con.commit();  // Commit transaction
        
    } catch (Exception e) {
        if (con != null) {
            try {
                con.rollback();  // Rollback on error
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        e.printStackTrace();
        throw e;
    } finally {
        if (rs != null) { try { rs.close(); } catch (SQLException e) { e.printStackTrace(); } }
        if (selectStmt != null) { try { selectStmt.close(); } catch (SQLException e) { e.printStackTrace(); } }
        if (updatestmt != null) { try { updatestmt.close(); } catch (SQLException e) { e.printStackTrace(); } }
        if (updateticstmt != null) { try { updateticstmt.close(); } catch (SQLException e) { e.printStackTrace(); } }
        if (con != null) { try { con.close(); } catch (SQLException e) { e.printStackTrace(); } }
    }
}


// ========================================
// movies.java Servlet (unchanged, but for reference)
// ========================================

@WebServlet("/movies")
public class movies extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        
        try {
            SecurityCheck.adoSecCheck(request);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        
        HttpSession ssnadmin = request.getSession(false);
        
        String moviename = request.getParameter("moviename");
        String star = request.getParameter("star");
        String startdate = request.getParameter("startdate");
        String enddate = request.getParameter("enddate");
        
        String slot912str = request.getParameter("slot912");
        boolean slot912 = Boolean.parseBoolean(slot912str != null ? slot912str.trim().toLowerCase() : "false");
        String slot912_db = String.valueOf(slot912);
        
        String slot1215str = request.getParameter("slot1215");
        boolean slot1215 = Boolean.parseBoolean(slot1215str != null ? slot1215str.trim().toLowerCase() : "false");
        String slot1215_db = String.valueOf(slot1215);
        
        String slot1518str = request.getParameter("slot1518");
        boolean slot1518 = Boolean.parseBoolean(slot1518str != null ? slot1518str.trim().toLowerCase() : "false");
        String slot1518_db = String.valueOf(slot1518);
        
        String slot1821str = request.getParameter("slot1821");
        boolean slot1821 = Boolean.parseBoolean(slot1821str != null ? slot1821str.trim().toLowerCase() : "false");
        String slot1821_db = String.valueOf(slot1821);
        
        String gp = request.getParameter("gp");
        String sp = request.getParameter("sp");
        String imagename = request.getParameter("imagename");
        String language = request.getParameter("language");
        String categoriesStr = request.getParameter("categories");
        
        try {
            SimpleDateFormat usdf = new SimpleDateFormat("yyyy-MM-dd");
            java.sql.Date startDate = new java.sql.Date(usdf.parse(startdate).getTime());
            java.sql.Date endDate = new java.sql.Date(usdf.parse(enddate).getTime());
            
            Long goldprice = (gp != null && !gp.isEmpty()) ? Long.parseLong(gp) : 0L;
            Long silverprice = (sp != null && !sp.isEmpty()) ? Long.parseLong(sp) : 0L;
            
            ssnadmin.setAttribute("goldprice", goldprice);
            ssnadmin.setAttribute("silverprice", silverprice);
            
            DBHandler db = new DBHandler();
            db.insertTblmovies(request, response, moviename, star, startDate, endDate,
                    slot912_db, slot1215_db, slot1518_db, slot1821_db,
                    goldprice, silverprice, imagename, language, categoriesStr);
            
            response.sendRedirect(request.getContextPath() + "/Admin/adminhomepage.jsp");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


// ========================================
// seats.java Servlet - Handles User Booking
// ========================================

package bookmyshow;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/seats")
public class seats extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        
        try {
            SecurityCheck.udoSecCheck(request);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        
        HttpSession ssnuser = request.getSession(false);
        if (ssnuser != null) {
            out.println("session user id / token     : " + ssnuser.getId());
            out.println("session last accessed time  : " + ssnuser.getLastAccessedTime());
            out.println("session is new              : " + ssnuser.isNew());
        }
        
        // Get parameters from request
        String moviename_seat = request.getParameter("moviename");
        String selectedSlot = request.getParameter("slot");
        String showdate = request.getParameter("showdate");
        
        String[] goldSeatIds = request.getParameterValues("goldseats");
        String[] silverSeatIds = request.getParameterValues("silverseats");
        
        int goldcount = (goldSeatIds != null) ? goldSeatIds.length : 0;
        int silvercount = (silverSeatIds != null) ? silverSeatIds.length : 0;
        
        String goldprice = request.getParameter("goldprice");
        int gp = Integer.parseInt(goldprice);
        
        String silverprice = request.getParameter("silverprice");
        int sp = Integer.parseInt(silverprice);
        
        int totalgold = goldcount * gp;
        int totalsilver = silvercount * sp;
        int totalprice = totalgold + totalsilver;
        
        ssnuser.setAttribute("totalprice", totalprice);
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        java.sql.Date dateofshow = null;
        
        try {
            dateofshow = new java.sql.Date(sdf.parse(showdate).getTime());
        } catch (ParseException e) {
            e.printStackTrace();
        }
        
        // Prepare seat strings
        String goldSeatsStr = (goldSeatIds != null && goldSeatIds.length > 0) 
            ? String.join(",", goldSeatIds) : "";
        String silverSeatsStr = (silverSeatIds != null && silverSeatIds.length > 0) 
            ? String.join(",", silverSeatIds) : "";
        
        // Store in session
        ssnuser.setAttribute("goldSeatsStr", goldSeatsStr);
        ssnuser.setAttribute("silverSeatsStr", silverSeatsStr);
        
        // Create slot array with only the selected slot
        String[] slotval = {selectedSlot};
        
        DBHandler db = new DBHandler();
        
        try {
            // Call update method that handles BOTH updating seats AND creating ticket
            db.updateTblSeats(request, moviename_seat, goldSeatsStr, silverSeatsStr, dateofshow, slotval);
            
            // Redirect to success page after successful booking
            response.sendRedirect(request.getContextPath() + "/bookingSuccess.jsp");
            
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/bookingFailed.jsp");
        }
    }
}

*/
//seats

/*package bookmyshow;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;



@WebServlet("/seats")
public class seats extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		try {
			SecurityCheck.udoSecCheck(request);
			SecurityCheck.adoSecCheck(request);
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		HttpSession ssnuser = request.getSession(false);
		HttpSession ssnadmin = request.getSession(false);
		 
		 ssnuser.getAttribute("goldprice");
		
		String moviename_seat = request.getParameter("moviename");
	        String selectedSlot = request.getParameter("slot"); 
	        String startdate_seat = request.getParameter("startdate");
	        String enddate_seat = request.getParameter("enddate");
	        
	        String[] goldSeatIds = request.getParameterValues("goldseats");
		    String[] silverSeatIds = request.getParameterValues("silverseats");
		    
		    int goldcount = (goldSeatIds != null ) ? goldSeatIds.length:0;
		    int silvercount = (silverSeatIds != null ) ? silverSeatIds.length:0;
		    
	        String goldprice = request.getParameter("goldprice");
	        int gp = Integer.parseInt(goldprice);
	        
	        String silverprice = request.getParameter("silverprice");
	        int sp = Integer.parseInt(silverprice);
	        int totalgold= goldcount * gp;
	        int totalsilver= silvercount * sp;
	        int totalprice =totalgold + totalsilver;
		
	        ssnuser.setAttribute("totalprice", totalprice);
	        
	    String slot912str = request.getParameter("slot912");
	    boolean slot912 = Boolean.parseBoolean(slot912str != null ? slot912str.trim().toLowerCase() : "false");
	    String slot912_db = String.valueOf(slot912);
	    
	    String slot1215str = request.getParameter("slot1215");
	    boolean slot1215 = Boolean.parseBoolean(slot1215str != null ? slot1215str.trim().toLowerCase() : "false");
	    String slot1215_db = String.valueOf(slot1215);
	    
	    String slot1518str = request.getParameter("slot1518");
	    boolean slot1518 = Boolean.parseBoolean(slot1518str != null ? slot1518str.trim().toLowerCase() : "false");
	    String slot1518_db = String.valueOf(slot1518);
	    
	    String slot1821str = request.getParameter("slot1821");
	    boolean slot1821 = Boolean.parseBoolean(slot1821str != null ? slot1821str.trim().toLowerCase() : "false");
	    String slot1821_db = String.valueOf(slot1821);
	    
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		java.sql.Date startDate = null;
		java.sql.Date endDate = null;
		try {
			startDate = new java.sql.Date(sdf.parse(startdate_seat).getTime());
			endDate = new java.sql.Date(sdf.parse(enddate_seat).getTime());
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		
		
	    
	    
	    Boolean sarr[] = new Boolean[4];
        sarr[0] = "slot912".equals(selectedSlot);
        sarr[1] = "slot1215".equals(selectedSlot);
        sarr[2] = "slot1518".equals(selectedSlot);
        sarr[3] = "slot1821".equals(selectedSlot);
        
	 
	 	String slotval[] = {"slot912","slot1215","slot1518","slot1821"};
	 	
	 	
		    DBHandler db = new DBHandler();
		    Connection con = db.getDBCon();
		    
		    String goldSeatsStr= null;
			String silverSeatsStr = null;
		 	db.insertSeatbooked(moviename_seat,goldseatsbooked,silverseatsbooked , startDate,
		 			 endDate,  sarr, slotval ,goldcount,silvercount );
		    goldSeatsStr= (goldSeatIds != null&& goldSeatIds.length > 0) ? String.join(",", goldSeatIds) : "";
		    silverSeatsStr= (silverSeatIds != null&& silverSeatIds.length > 0) ? String.join(",", silverSeatIds) : "";
		    
			goldSeatsStr=  (String) ssnuser.getAttribute("goldSeatsStr");
			silverSeatsStr = (String) ssnuser.getAttribute("silverSeatsStr");
			
			String showdate = request.getParameter("showdate");
			java.sql.Date dateofshow = null;
			try {
			    dateofshow = new java.sql.Date(sdf.parse(showdate).getTime());
			} catch (ParseException e) {
			    e.printStackTrace();
			}

			String[] slots = {selectedSlot}; 
			
			////////////////////////////////////////////////////////////////////////////////////////////////////
			
			PreparedStatement updatestmt = null;
			PreparedStatement updateticstmt = null;
			
			int results = 0;
			int ticresults =0;
			ResultSet rs = null;
			
			
			if(goldSeatsStr !=null && !goldSeatsStr.isEmpty()) {
				String[] splitgold =goldSeatsStr.split(",");
				//goldcount=splitgold.length ;
			}
			if(silverSeatsStr !=null && !silverSeatsStr.isEmpty()) {
				String[] splitsilver =silverSeatsStr.split(",");
				// silvercount=splitsilver.length;
			}

			 List<java.sql.Date> showdates =(List<java.sql.Date>) ssnuser.getAttribute("showDatesList");
			
				try {	
						con = db.getDBCon();
						
						for(java.sql.Date i : showdates)
						{
							
							
						for(String slot: slotval) {
							
							
							
							updatestmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked=? , silverseatsbooked=? ,goldavailseats=50-?,silveravailseats=50-? where moviename=? and dateofshow=? and slotofshow=?");

							updatestmt.setString(1, goldSeatsStr);
							updatestmt.setString(2, silverSeatsStr);
							updatestmt.setInt(3, goldcount);
							updatestmt.setInt(4, silvercount);
							updatestmt.setString(5, moviename_seat);
							updatestmt.setDate(6,i );
							updatestmt.setString(7, slot);
							
						
							results = updatestmt.executeUpdate();

						
						}
						
						  if(results > 0) {
					            String name = (String) ssnuser.getAttribute("fullname");
					            long contactinfo = (Long) ssnuser.getAttribute("contact");
					            String mail = (String) ssnuser.getAttribute("em");
					           
					            
					            for(String slot : slotval) {
					                updateticstmt = con.prepareStatement(
					                    "INSERT INTO tblticket(moviename, unm, mob, emailid, goldseatsbooked, silverseatsbooked, dateofshow, slots, totalprice) VALUES(?,?,?,?,?,?,?,?,?)"
					                );
					                
					                updateticstmt.setString(1, moviename_seat);
					                updateticstmt.setString(2, name);
					                updateticstmt.setLong(3, contactinfo);
					                updateticstmt.setString(4, mail);
					                updateticstmt.setString(5, goldSeatsStr);
					                updateticstmt.setString(6, silverSeatsStr);
					                updateticstmt.setDate(7, i);
					                updateticstmt.setString(8, slot);
					                updateticstmt.setInt(9, totalprice);
					                
					                ticresults = updateticstmt.executeUpdate();
					                updateticstmt.close();
					            }
					        }
					        
					        
						}
						con.commit();
							
						}catch(Exception e) {
							e.printStackTrace();
						}finally {

							if (updatestmt != null) { 
								try {
									updatestmt.close();
								} catch (SQLException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								} 
							}
							if (con != null) {
								try {
									con.close();
								} catch (SQLException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}
							}
						}
				
				
				
	}
	
}	
*/















					
			/*		if(results >0 ) {
						updateticstmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked=? , silverseatsbooked=? ,goldavailseats=50-?,silveravailseats=50-? where moviename=? and dateofshow=? and slotofshow=?");

						updateticstmt.setString(1, goldSeatsStr);
						updateticstmt.setString(2, silverSeatsStr);
						updateticstmt.setInt(3, goldcount);
						updateticstmt.setInt(4, silvercount);
						updateticstmt.setString(5, moviename_seat);
						updateticstmt.setDate(7,showDate );
						updateticstmt.setString(8, slotval[j]);
						
						ticresults = updateticstmt.executeUpdate();

					}*/
			

			
			
			
			
			
			
			/* List<java.sql.Date> dateofshow =(List<java.sql.Date>) ssnuser.getAttribute("showDatesList");
			String [] slots = (String[]) ssnuser.getAttribute("slotval");*/
			/*
			String showdate = request.getParameter("showDate");
			java.sql.Date dateofshow = null;
			try {
				dateofshow = new java.sql.Date(sdf.parse(startdate_seat).getTime());
			}catch (ParseException e) {
				e.printStackTrace();
			}*/
			
		/*	String[] slots = request.getParameterValues("slotval");*/
			
		/*	for(int i =0 ; i<slots.length ; i++) {
				 slots[i] = request.getParameter("slotval[i]");
			}*/
			
		 /*	try {
				db.insertSeatbooked(con,request,moviename_seat ,goldSeatIds,silverSeatIds, startDate,
						 endDate,  sarr, slotval );
		 		
		 		db.updateTblSeats(request,moviename_seat, goldSeatsStr, silverSeatsStr,(Date) dateofshow,slots);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		   */
		    
		    
		    
		    
		    

	
	
	 /*   int goldcount = (goldSeatIds != null ) ? goldSeatIds.length:0;
    int silvercount = (silverSeatIds != null ) ? silverSeatIds.length:0;
    
    int goldseatsbooked=0;
    int silverseatsbooked =0;
    
    if(goldcount>0){
    	for (int i = 0; i < goldSeatIds.length; i++) {
    		goldseatsbooked= Integer.parseInt(goldSeatIds[i]);
        }
    }
    
    
    if(silvercount>0){
    	for (int i = 0; i < silverSeatIds.length; i++) {
    		silverseatsbooked= Integer.parseInt(silverSeatIds[i]);
        }
    }*/
	 
    /* request.setAttribute("goldseatNumber", selectedGoldSeatIds);
    request.setAttribute("silverseatNumber", selectedSilverSeatIds); */
    
   
     /*   request.getRequestDispatcher("/movies_insert").forward(request, response);*/
	
/*  String goldPriceStr = request.getParameter("goldprice");
String silverPriceStr = request.getParameter("silverprice");*/
/* try {
    String goldPriceStr = request.getParameter("goldprice");
    String silverPriceStr = request.getParameter("silverprice");
    
    if (goldPriceStr != null && !goldPriceStr.isEmpty()) {
        goldPrice = Integer.parseInt(goldPriceStr);
    }
    if (silverPriceStr != null && !silverPriceStr.isEmpty()) {
        silverPrice = Integer.parseInt(silverPriceStr);
    }
} catch (NumberFormatException e) {
    out.println("<h3>Error: Invalid seat prices.</h3>");
    
}*/
/*out.println("<!-- Debug: Session attributes -->");
out.println("<!-- fullname: " + name + " -->");
out.println("<!-- contact: " + contactInfo + " -->");
out.println("<!-- em: " + email + " -->");*/
