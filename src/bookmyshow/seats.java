package bookmyshow;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	 try {
             SecurityCheck.udoSecCheck(request);
         } catch (Exception e) {
           
             e.printStackTrace();
       
         }
        PrintWriter out = response.getWriter();
        DBHandler db = new DBHandler();
        Connection con = null;
        PreparedStatement updateStmt = null;
        PreparedStatement ticStmt = null;
        PreparedStatement checkstmt = null;
        PreparedStatement insertStmt = null;
        PreparedStatement stmt = null;
        ResultSet rs =null;
        int result=0;
        
        HttpSession ssnuser = request.getSession(false);
        if(ssnuser == null){
            response.sendRedirect("userlogin.jsp");
            return;
        }
        
        String name=(String)ssnuser.getAttribute("fullname");
        Long contactInfo=(Long)ssnuser.getAttribute("contact");
        String email=(String)ssnuser.getAttribute("em");

        
        String moviename = request.getParameter("moviename");
        String selectedSlot = request.getParameter("slot");
        

        String[] goldSeatIds = request.getParameterValues("goldseats");
        String[] silverSeatIds = request.getParameterValues("silverseats");

      
        int goldCount =(goldSeatIds !=null) ? goldSeatIds.length :0;
        int silverCount =(silverSeatIds !=null) ? silverSeatIds.length :0;

       
        int goldPrice = Integer.parseInt(request.getParameter("goldprice"));
        int silverPrice =Integer.parseInt(request.getParameter("silverprice"));
       
        int totalPrice = (goldCount * goldPrice) + (silverCount * silverPrice);
        ssnuser.setAttribute("totalprice", totalPrice);
        
        String goldSeatsStr =(goldSeatIds != null && goldSeatIds.length > 0) ? String.join(",", goldSeatIds) : "0";
        String silverSeatsStr =(silverSeatIds != null && silverSeatIds.length > 0)? String.join(",", silverSeatIds) : "0";

        

        String dateofshow = request.getParameter("showdate");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        java.sql.Date showDate = null;

        try {
            if (dateofshow !=null && !dateofshow.isEmpty()) {
                showDate = new java.sql.Date(sdf.parse(dateofshow).getTime());
            }
        } catch (ParseException e) {
           
            e.printStackTrace();
            
        }

       /* List<java.sql.Date> showDates = (List<java.sql.Date>) ssnuser.getAttribute("showDatesList");
        if(showDates == null || showDates.isEmpty()) {
        showDates = List.of(showDate);
        }*/
       
        List<java.sql.Date> showDates = List.of(showDate);
        
        try {
            con = db.getDBCon();
            con.setAutoCommit(false);

            for(java.sql.Date date :showDates) {
            	
            	checkstmt=con.prepareStatement("select goldseatsbooked,silverseatsbooked from tblseatsbooked where moviename=? and dateofshow=? and slotofshow=?");
            	
            	checkstmt.setString(1, moviename);
            	checkstmt.setDate(2, date);
            	checkstmt.setString(3,selectedSlot);
            	
            	rs = checkstmt.executeQuery();
            
            	ArrayList<String> alreadybookedgold = new ArrayList<>();
            	ArrayList<String> alreadybookedsilver = new ArrayList<>();
            	
            	if(rs.next()) {
            		String bookedgold = rs.getString("goldseatsbooked");
            		String bookedsilver = rs.getString("silverseatsbooked");
            		
            		if(alreadybookedgold !=null && bookedgold!=null) {
            			for(String abgold :bookedgold.split(",")) {
            				alreadybookedgold.add(abgold);
            			}
            		}
            		
            		if(alreadybookedsilver !=null && bookedgold!=null) {
            			for(String absilver :bookedsilver.split(",")) {
            				alreadybookedsilver.add(absilver);
            			}
            		}
            		
            		//new
            		if(goldSeatIds != null) {
            			for(String g :goldSeatIds) {
            				if(!alreadybookedgold.contains(g)) {
            					alreadybookedgold.add(g);
            				}
            			}
            		}
            		
            		if(silverSeatIds != null) {
            			for(String s :silverSeatIds) {
            				if(!alreadybookedsilver.contains(s)) {
            					alreadybookedsilver.add(s);
            				}
            			}
            		}
            		
            		String updatedGoldSeats = alreadybookedgold.isEmpty()?"0":String.join(",", alreadybookedgold);
            		String updatedSilverSeats = alreadybookedsilver.isEmpty()?"0":String.join(",", alreadybookedsilver);
            		
            		int goldavailable =50-alreadybookedgold.size();
            		int silveravailable =50-alreadybookedsilver.size();
            		
            		stmt = con.prepareStatement("select count(*) from tblseatsbooked where moviename=? and dateofshow=? and slotofshow=?");
            		
            		stmt.setString(1, moviename);
            		stmt.setDate(2, date);
            		stmt.setString(3, selectedSlot);
            		rs= stmt.executeQuery();
            	
            		if(rs.next()) {
            			updateStmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked = ?, silverseatsbooked = ?, goldavailseats = 50 - ?, silveravailseats = 50 - ? where moviename = ? and dateofshow = ? and slotofshow = ?");
                        
                    	updateStmt.setString(1,updatedGoldSeats);
                    	updateStmt.setString(2,updatedSilverSeats);
                    	updateStmt.setInt(3,goldavailable);
                    	updateStmt.setInt(4,silveravailable);
                    	updateStmt.setString(5,moviename);
                    	updateStmt.setDate(6,date);
                    	updateStmt.setString(7,selectedSlot);
                    	
                    	result= updateStmt.executeUpdate();
                    	
                    	
            		}
            		
            		if(result>0) {
            			ticStmt = con.prepareStatement( "insert into tblticket(moviename, unm, mob, emailid, goldseatsbooked, silverseatsbooked, dateofshow, slots, totalprice) values (?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        
                    	ticStmt.setString(1,moviename);
                    	ticStmt.setString(2,name);
                    	ticStmt.setLong(3,contactInfo!= null ? contactInfo : 0L);
                    	ticStmt.setString(4,email);
                    	ticStmt.setString(5,goldSeatsStr);
                    	ticStmt.setString(6,silverSeatsStr);
                    	ticStmt.setDate(7,date);
                    	ticStmt.setString(8,selectedSlot);
                    	ticStmt.setInt(9,totalPrice);

                    	ticStmt.executeUpdate();
                    	
            		}
            	}
            }
            
            
            
            
            
/*            for (java.sql.Date date : showDates) {
              
            	updateStmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked = ?, silverseatsbooked = ?, goldavailseats = 50 - ?, silveravailseats = 50 - ? where moviename = ? and dateofshow = ? and slotofshow = ?");
                
            	updateStmt.setString(1,goldSeatsStr);
            	updateStmt.setString(2,silverSeatsStr);
            	updateStmt.setInt(3,goldCount);
            	updateStmt.setInt(4,silverCount);
            	updateStmt.setString(5,moviename);
            	updateStmt.setDate(6,date);
            	updateStmt.setString(7,selectedSlot);

                int result = updateStmt.executeUpdate();

                if (result > 0) {
                  

                	ticStmt = con.prepareStatement( "insert into tblticket(moviename, unm, mob, emailid, goldseatsbooked, silverseatsbooked, dateofshow, slots, totalprice) values (?, ?, ?, ?, ?, ?, ?, ?, ?)");
                   
                	ticStmt.setString(1,moviename);
                	ticStmt.setString(2,name);
                	ticStmt.setLong(3,contactInfo!= null ? contactInfo : 0L);
                	ticStmt.setString(4,email);
                	ticStmt.setString(5,goldSeatsStr);
                	ticStmt.setString(6,silverSeatsStr);
                	ticStmt.setDate(7,date);
                	ticStmt.setString(8,selectedSlot);
                	ticStmt.setInt(9,totalPrice);

                	ticStmt.executeUpdate();
                	ticStmt.close();
                } 
                else {
                    
                    throw new SQLException("Failed to update seat booking for date: " + date);
                }
                updateStmt.close();
            }*/

            con.commit();
         
        
            
            
            response.sendRedirect(request.getContextPath()+"/User/userhomepage.jsp");
            
            
        } catch (Exception e) {
         e.printStackTrace();
            out.println("<p>Error -" + e.getMessage() + "</p>");
        } finally {
        	try {
				if(updateStmt !=null)updateStmt.close();
				if(ticStmt !=null)ticStmt.close();
				if(stmt !=null)stmt.close();
				if(checkstmt !=null)checkstmt.close();
				if(con !=null)con.close();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
           
    
           
        }
    }
}






