package bookmyshow;


import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import java.time.temporal.ChronoUnit;
import bookmyshow.insertMovie;
import oracle.jdbc.pool.OracleDataSource;

public class DBHandler{
	
		PreparedStatement stmt = null;
		Connection con = null;
		
		public Connection getDBCon(){
			
			try{
				OracleDataSource ods = new OracleDataSource();
				ods.setURL("jdbc:oracle:thin:@localhost:1521:xe");
				con = ods.getConnection("book","icsd");
			}catch(SQLException e){
				e.printStackTrace();
			}
			return con;
		}
		
		public boolean isValidAdmin(String strUnm,String strPwd) {
			boolean result = false;
			Connection con = getDBCon();
			PreparedStatement stmt ;
			try {
				stmt = con.prepareStatement("select * from showadmin where username=? and password=?");
				stmt.setString(1, strUnm);
				stmt.setString(2, strPwd);
				
				ResultSet rs = stmt.executeQuery();
				if(rs.next()) {
					result=true;
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return result;
		}
		
		public boolean isValidUser(String strEmail,String strPwd) {
			boolean result = false;
			Connection con = getDBCon();
			PreparedStatement stmt ;
			try {
				stmt = con.prepareStatement("select * from showuser where email=? and password=?");
				stmt.setString(1, strEmail);
				stmt.setString(2, strPwd);
				
				ResultSet rs = stmt.executeQuery();
				if(rs.next()) {
					result=true;
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return result;
		}
		
		
		public List<insertMovie> getTblMovies() throws SQLException {
		    List<insertMovie> movieList = new LinkedList<insertMovie>();
		    Connection con = null;
		    PreparedStatement pstmt = null;
		    ResultSet rs = null;
		    
		    try {
		        con = getDBCon(); 
		       
		      // pstmt = con.prepareStatement("select * from tblmovies m FULL OUTER JOIN tblmoviecategories t on m.movieid = t.movieid");
		        pstmt = con.prepareStatement("select * from tblmovies ");
		     //   pstmt.setInt(1, catid);
		        rs = pstmt.executeQuery();
		        
		        while (rs.next()) {
		            movieList.add(new insertMovie(
		                rs.getLong("movieid"),
		                rs.getString("moviename"), 
		                rs.getString("stars"), 
		                rs.getString("startdate"), 
		                rs.getString("enddate"), 
		                rs.getString("slot912"), 
		                rs.getString("slot1215"), 
						rs.getString("slot1518"), 
						rs.getString("slot1821"), 
						rs.getLong("goldprice"), 
						rs.getLong("silverprice"), 
						rs.getString("imagename"), 
						rs.getString("language"),
						rs.getString("category")

		            ));
		        }
		        rs.close();
		        pstmt.close();
		        con.close();
		    } 
		    
		    catch (SQLException e) {
		        e.printStackTrace();
		    } 
		 
		    return movieList;
		}
		
		public List<insertMovie> getTblLanguages(String language) throws SQLException {
		    List<insertMovie> langList = new LinkedList<insertMovie>();
		    Connection con = null;
		    PreparedStatement pstmt = null;
		    ResultSet rs = null;
		    
		    try {
		        con = getDBCon(); 
		       
		        pstmt = con.prepareStatement("select * from tblmovies m FULL OUTER JOIN tblmoviecategories t on m.movieid = t.movieid where language=?");
		        pstmt.setString(1, language);
		        rs = pstmt.executeQuery();
		        
		        while (rs.next()) {
		        	langList.add(new insertMovie(
		                rs.getLong("movieid"),
		                rs.getString("moviename"), 
		                rs.getString("stars"), 
		                rs.getString("startdate"), 
		                rs.getString("enddate"), 
		                rs.getString("slot912"), 
		                rs.getString("slot1215"), 
						rs.getString("slot1518"), 
						rs.getString("slot1821"), 
						rs.getLong("goldprice"), 
						rs.getLong("silverprice"), 
						rs.getString("imagename"), 
						rs.getString("language"),
						rs.getString("category")

		            ));
		        }
		        rs.close();
		        pstmt.close();
		        con.close();
		    } 
		    
		    catch (SQLException e) {
		        e.printStackTrace();
		    } 
		 
		    return langList;
		}
		
		public List<insertMovie> getTblcategory(String category) throws SQLException {
		    List<insertMovie> catList = new LinkedList<insertMovie>();
		    Connection con = null;
		    PreparedStatement pstmt = null;
		    ResultSet rs = null;
		    
		    try {
		        con = getDBCon(); 
		       String sql = " select m.movieid,m.moviename,m.stars,m.startdate,m.enddate,m.slot912," + 
		       		" m.slot1215,m.slot1518,m.slot1821,m.goldprice,m.silverprice,m.imagename,m.language," + 
		       		" t.category   from tblmovies m  JOIN tblmoviecategories t " + 
		       		" on m.moviename = t.moviename  where t.category=?" ;
		       // pstmt = con.prepareStatement("select * from tblmovies m FULL OUTER JOIN tblmoviecategories t on m.movieid = t.movieid where category=?");
		       
		       pstmt= con.prepareStatement(sql);
		       pstmt.setString(1, category);
		        rs = pstmt.executeQuery();
		        
		        while (rs.next()) {
		        	catList.add(new insertMovie(
		                rs.getLong("movieid"),
		                rs.getString("moviename"), 
		                rs.getString("stars"), 
		                rs.getString("startdate"), 
		                rs.getString("enddate"), 
		                rs.getString("slot912"), 
		                rs.getString("slot1215"), 
						rs.getString("slot1518"), 
						rs.getString("slot1821"), 
						rs.getLong("goldprice"), 
						rs.getLong("silverprice"), 
						rs.getString("imagename"), 
						rs.getString("language"),
						rs.getString("category")

		            ));
		        }
		        rs.close();
		        pstmt.close();
		        con.close();
		    } 
		    
		    catch (SQLException e) {
		        e.printStackTrace();
		    } 
		 
		    return catList;
		}
		
		public List<insertMovie> getTblMoviesbyimage(String imagename) throws SQLException {
		    List<insertMovie> lst = new LinkedList<insertMovie>();
		    Connection con = null;
		    PreparedStatement pstmt = null;
		    ResultSet rs = null;
		    
		    try {
		        con = getDBCon(); 
		       
		       pstmt = con.prepareStatement("SELECT * FROM tblmovies m FULL OUTER JOIN tblmoviecategories t ON m.moviename = t.moviename WHERE imagename=?");
		       pstmt.setString(1,imagename);
		        rs = pstmt.executeQuery();
		        
		        while (rs.next()) {
		            lst.add(new insertMovie(
		                rs.getLong("movieid"),
		                rs.getString("moviename"), 
		                rs.getString("stars"), 
		                rs.getString("startdate"), 
		                rs.getString("enddate"), 
		                rs.getString("slot912"), 
		                rs.getString("slot1215"), 
						rs.getString("slot1518"), 
						rs.getString("slot1821"), 
						rs.getLong("goldprice"), 
						rs.getLong("silverprice"), 
						rs.getString("imagename"), 
						rs.getString("language"),
						rs.getString("category")

		            ));
		        }
		        rs.close();
		        pstmt.close();
		        con.close();
		    } 
		    
		    catch (SQLException e) {
		        e.printStackTrace();
		    } 
		 
		    return lst;
		}
		
		public void insertTblmovies(HttpServletRequest request,HttpServletResponse response,String moviename, String star,
		        java.sql.Date startDate, java.sql.Date endDate,
		        String slot912_db, String slot1215_db, String slot1518_db, String slot1821_db,
		        Long goldprice, Long silverprice, String imagename, String language, String categoriesStr) {
			
			try {
				SecurityCheck.adoSecCheck(request);
			} catch (Exception e1) {
			
				e1.printStackTrace();
			}
			
		    Connection con = getDBCon();
		    PreparedStatement stmt = null;
		    PreparedStatement categoryStmt = null;
		
		    int movieRows=0;
		    
		    
		    try {
		    	 /*con = ;*/
		       con.setAutoCommit(false);
		        String sql="insert into tblmovies(moviename,stars,startDate,endDate,slot912,slot1215,slot1518,slot1821,goldprice,silverprice,imagename,language,category) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
		        stmt = con.prepareStatement(sql);
		        
		     
		        stmt.setString(1,moviename);
		        stmt.setString(2,star);
		        stmt.setDate(3,startDate);
		        stmt.setDate(4,endDate);
		        stmt.setString(5,slot912_db);
		        stmt.setString(6,slot1215_db);
		        stmt.setString(7,slot1518_db);
		        stmt.setString(8,slot1821_db);
		        stmt.setLong(9,goldprice);
		        stmt.setLong(10,silverprice);
		        stmt.setString(11,imagename);
		        stmt.setString(12,language);
		        stmt.setString(13, categoriesStr);
		         movieRows = stmt.executeUpdate();
		        
		        if (movieRows > 0 && categoriesStr != null && !categoriesStr.trim().isEmpty()) {
		            String[] categories = categoriesStr.split(",");
		            categoryStmt = con.prepareStatement(
		                "insert into tblmoviecategories (moviename, category) values (?, ?)");
		            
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
		     
		        categoryStmt.close();
		        stmt.close();
		        
		    } catch(Exception e) {
		       
		        e.printStackTrace();
		    }
		    
		    
		    
		  //seats
		    if (movieRows > 0) {
		    	/*con = getDBCon();*/
		    	String moviename_seat=moviename;
			       
		        Boolean sarr[] = {
		            Boolean.parseBoolean(slot912_db),
		            Boolean.parseBoolean(slot1215_db),
		            Boolean.parseBoolean(slot1518_db),
		            Boolean.parseBoolean(slot1821_db)
		        };
		        String slotval[] = {"slot912", "slot1215", "slot1518", "slot1821"};
		        
		        try {
		           insertSeatbooked(con,request,response,moviename_seat, null, null, startDate, endDate, sarr, slotval);
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
	    	
	        
	        try {
				con.commit();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		    
		}   
		
		
		
		    

		//tblseatsbooked	
		public void insertSeatbooked(Connection con , HttpServletRequest request,HttpServletResponse response,String moviename_seat ,String []goldSeatIds,String [] silverSeatIds,java.sql.Date startDate,java.sql.Date endDate, Boolean sarr[] ,String slotval[]) throws ServletException, IOException, SQLException
	{			
	
	try {
		SecurityCheck.adoSecCheck(request);
		SecurityCheck.udoSecCheck(request);
	} catch (Exception e1) {
		
		e1.printStackTrace();
	}
	
				HttpSession ssnuser = request.getSession(false);
				
				
			
				PreparedStatement sstmt = null;
			
				int[] seatin=null;
				
				String goldSeatsStr= null;
				String silverSeatsStr = null;
				
				
				try { 
			     LocalDate sDate = startDate.toLocalDate();
			     LocalDate eDate = endDate.toLocalDate();
			     
			
	            LocalDate allDates = sDate;
	            long daysDifference = ChronoUnit.DAYS.between(sDate, eDate);
	            
	            List<java.sql.Date> showDatesList = new ArrayList<>();
	            for(int i=0 ; i<=daysDifference ; i++)
	            {
	            	showDatesList.add(java.sql.Date.valueOf(allDates));
	            	allDates = allDates.plusDays(1);
	            }
	            
	            
					int ttlgoldseats=50;
					int ttlsilverseats=50;
					
				 goldSeatsStr= (goldSeatIds != null&& goldSeatIds.length > 0) 
							? String.join(",", goldSeatIds) : "";

					 silverSeatsStr =(silverSeatIds != null &&silverSeatIds.length > 0) 
							? String.join(",", silverSeatIds) : "";

					 int goldcount =(goldSeatIds != null ) ? goldSeatIds.length:0;
					    int silvercount =(silverSeatIds != null ) ? silverSeatIds.length:0;
					 
					    int goldavailseats = ttlgoldseats - goldcount;
					    int silveravailseats = ttlsilverseats - silvercount;
			
					   
				ssnuser.setAttribute("showDatesList", showDatesList);	    
		  ssnuser.setAttribute("goldSeatsStr", goldSeatsStr);
		    ssnuser.setAttribute("silverSeatsStr", silverSeatsStr);
		  
		    
			for(java.sql.Date showDate : showDatesList)
			{
				
				for(int j =0 ; j<sarr.length ; j++) 
				{
            		if(sarr[j]==true )
            		{
            		sstmt = con.prepareStatement("insert into tblseatsbooked(moviename,ttlgoldseats,ttlsilverseats,goldseatsbooked,silverseatsbooked,dateofshow,goldavailseats,silveravailseats,slotofshow) values(?,?,?,?,?,?,?,?,?)");
            		
            			sstmt.setString(1, moviename_seat);
            			sstmt.setInt(2, ttlgoldseats);
            			sstmt.setInt(3, ttlsilverseats);
            			sstmt.setString(4, goldSeatsStr);
            			sstmt.setString(5, silverSeatsStr);
            			sstmt.setDate(6,showDate );
            			sstmt.setInt(7, goldavailseats);
            			sstmt.setInt(8, silveravailseats);
            			sstmt.setString(9, slotval[j]);
            			
            			sstmt.addBatch();
            			 seatin = sstmt.executeBatch();
            			
            			 
            			
            		}
            	
            		
            		
            	/*		if (seatin != null  ) {
        				if(con !=null)
        				{
        					con.commit();
        				}
        				
       			}*/
				
			}
		}
			
				 
		   
           	
		
		
	}
            	catch(Exception e) {
		e.printStackTrace();
	}finally {
     
        if (sstmt != null) { 
            sstmt.close(); 
        }
        if (con != null) {
            con.close();
        }
    	}
				
	
		
		
	
		
	}	



	//update method 
		
		public void updateTblSeats(HttpServletRequest request, String moviename_seat,
		        String goldSeatsStr, String silverSeatsStr, java.sql.Date dateofshow, String[] slotval)
		        throws ServletException, IOException, SQLException {

		    Connection con = null;
		    PreparedStatement selectStmt = null;
		    PreparedStatement updatestmt = null;
		    PreparedStatement updateticstmt = null;
		    ResultSet rs = null;

		    HttpSession ssnuser = request.getSession(false);
		    int goldcount = (goldSeatsStr != null && !goldSeatsStr.isEmpty()) ? goldSeatsStr.split(",").length : 0;
		    int silvercount = (silverSeatsStr != null && !silverSeatsStr.isEmpty()) ? silverSeatsStr.split(",").length : 0;

		    try {
		        con = getDBCon();
		        con.setAutoCommit(false);

		        for (String slot : slotval) {
		            System.out.println(" Updating for slot: " + slot);

		            selectStmt = con.prepareStatement(
		                "SELECT goldseatsbooked, silverseatsbooked, goldavailseats, silveravailseats " +
		                "FROM tblseatsbooked WHERE moviename=? AND dateofshow=? AND slotofshow=?");
		            selectStmt.setString(1, moviename_seat);
		            selectStmt.setDate(2, dateofshow);
		            selectStmt.setString(3, slot);
		            rs = selectStmt.executeQuery();

		            if (!rs.next()) {
		                System.out.println(" No record found in tblseatsbooked for: " + moviename_seat + " | " + slot);
		                continue;
		            }

		            String existingGoldSeats = rs.getString("goldseatsbooked");
		            String existingSilverSeats = rs.getString("silverseatsbooked");
		            int currentGoldAvail = rs.getInt("goldavailseats");
		            int currentSilverAvail = rs.getInt("silveravailseats");

		            existingGoldSeats = (existingGoldSeats != null) ? existingGoldSeats : "";
		            existingSilverSeats = (existingSilverSeats != null) ? existingSilverSeats : "";

		            if (goldcount > currentGoldAvail || silvercount > currentSilverAvail) {
		                System.out.println(" Not enough seats available!");
		                continue;
		            }

		            String finalGoldSeats = existingGoldSeats.isEmpty() ? goldSeatsStr : existingGoldSeats + "," + goldSeatsStr;
		            String finalSilverSeats = existingSilverSeats.isEmpty() ? silverSeatsStr : existingSilverSeats + "," + silverSeatsStr;

		            int newGoldAvail = currentGoldAvail - goldcount;
		            int newSilverAvail = currentSilverAvail - silvercount;

		            updatestmt = con.prepareStatement(
		                "UPDATE tblseatsbooked SET goldseatsbooked=?, silverseatsbooked=?, goldavailseats=?, silveravailseats=? " +
		                "WHERE moviename=? AND dateofshow=? AND slotofshow=?");

		            updatestmt.setString(1, finalGoldSeats);
		            updatestmt.setString(2, finalSilverSeats);
		            updatestmt.setInt(3, newGoldAvail);
		            updatestmt.setInt(4, newSilverAvail);
		            updatestmt.setString(5, moviename_seat);
		            updatestmt.setDate(6, dateofshow);
		            updatestmt.setString(7, slot);

		            int updated = updatestmt.executeUpdate();
		            System.out.println("Rows updated: " + updated);

		            if (updated > 0) {
		                String name = (String) ssnuser.getAttribute("fullname");
		                Long contactinfo = (Long) ssnuser.getAttribute("contact");
		                String mail = (String) ssnuser.getAttribute("em");
		                Integer totalprice = (Integer) ssnuser.getAttribute("totalprice");

		                System.out.println("Inserting ticket for " + name);

		                updateticstmt = con.prepareStatement(
		                    "INSERT INTO tblticket(moviename, unm, mob, emailid, goldseatsbooked, silverseatsbooked, dateofshow, slots, totalprice) VALUES(?,?,?,?,?,?,?,?,?)");

		                updateticstmt.setString(1, moviename_seat);
		                updateticstmt.setString(2, name);
		                updateticstmt.setLong(3, contactinfo);
		                updateticstmt.setString(4, mail);
		                updateticstmt.setString(5, goldSeatsStr);
		                updateticstmt.setString(6, silverSeatsStr);
		                updateticstmt.setDate(7, dateofshow);
		                updateticstmt.setString(8, slot);
		                updateticstmt.setInt(9, totalprice);

		                updateticstmt.executeUpdate();
		            }
		        }

		        con.commit();
		        System.out.println(" Update successful and committed.");

		    } catch (Exception e) {
		        if (con != null) con.rollback();
		        e.printStackTrace();
		    } finally {
		        if (rs != null) rs.close();
		        if (selectStmt != null) selectStmt.close();
		        if (updatestmt != null) updatestmt.close();
		        if (updateticstmt != null) updateticstmt.close();
		        if (con != null) con.close();
		    }
		}	
		
		
/*
public void updateTblSeats(HttpServletRequest request, String moviename_seat, String goldSeatsStr, String silverSeatsStr, 
        java.sql.Date dateofshow, String[] slotval) throws ServletException, IOException, SQLException {
    
    Connection con = null;
    PreparedStatement selectStmt = null;
    PreparedStatement updatestmt = null;
    PreparedStatement updateticstmt = null;
    ResultSet rs = null;
    
    HttpSession ssnuser = request.getSession(false);
    
 
    int goldcount = 0;
    int silvercount = 0;
    
    if(goldSeatsStr != null && !goldSeatsStr.isEmpty()) {
        String[] splitgold = goldSeatsStr.split(",");
        goldcount = splitgold.length;
    }
    if(silverSeatsStr != null && !silverSeatsStr.isEmpty()) {  
        String[] splitsilver = silverSeatsStr.split(",");
        silvercount = splitsilver.length;
    }
    
    try {
        con = getDBCon();
        con.setAutoCommit(false);  
        
        for(String slot : slotval) {
            
        
            selectStmt = con.prepareStatement(
                "SELECT goldseatsbooked, silverseatsbooked, goldavailseats, silveravailseats FROM tblseatsbooked WHERE moviename=? AND dateofshow=? AND slotofshow=?");
            selectStmt.setString(1, moviename_seat);
            selectStmt.setDate(2, dateofshow);
            selectStmt.setString(3, slot);
            rs = selectStmt.executeQuery();
            
            if(!rs.next()) {
                throw new SQLException("not found");
            }
            
         
            String existingGoldSeats = rs.getString("goldseatsbooked");
            String existingSilverSeats = rs.getString("silverseatsbooked");
            int currentGoldAvail = rs.getInt("goldavailseats");
            int currentSilverAvail = rs.getInt("silveravailseats");
            
           
            if(goldcount > currentGoldAvail) {
                throw new SQLException("Not enough gold seats available");
            }
            if(silvercount > currentSilverAvail) {
                throw new SQLException("Not enough silver seats available");
            }
            
            
            String finalGoldSeats = existingGoldSeats;
            if(goldSeatsStr != null && !goldSeatsStr.isEmpty()) {
                if(existingGoldSeats.isEmpty()) {
                    finalGoldSeats = goldSeatsStr;  
                } else {
                    finalGoldSeats = existingGoldSeats + "," + goldSeatsStr;  
                }
            }
            
            String finalSilverSeats = existingSilverSeats;
            if(silverSeatsStr != null && !silverSeatsStr.isEmpty()) {
                if(existingSilverSeats.isEmpty()) {
                    finalSilverSeats = silverSeatsStr;  
                } else {
                    finalSilverSeats = existingSilverSeats + "," + silverSeatsStr;  
                }
            }
       
            int newGoldAvail = currentGoldAvail - goldcount;
            int newSilverAvail = currentSilverAvail - silvercount;
            
            rs.close();
            selectStmt.close();
            
            
            updatestmt = con.prepareStatement(
                "UPDATE tblseatsbooked SET goldseatsbooked=?, silverseatsbooked=?, goldavailseats=?, silveravailseats=? WHERE moviename=? AND dateofshow=? AND slotofshow=?");
            
            updatestmt.setString(1, finalGoldSeats);     
            updatestmt.setString(2, finalSilverSeats);   
            updatestmt.setInt(3, newGoldAvail);           
            updatestmt.setInt(4, newSilverAvail);         
            updatestmt.setString(5, moviename_seat);
            updatestmt.setDate(6, dateofshow);
            updatestmt.setString(7, slot);
            
            int results = updatestmt.executeUpdate();
            updatestmt.close();
            
       
            if(results > 0) {
                String name = (String) ssnuser.getAttribute("fullname");
                Long contactinfo = (Long) ssnuser.getAttribute("contact");
                String mail = (String) ssnuser.getAttribute("em");
                Integer totalprice = (Integer) ssnuser.getAttribute("totalprice");
                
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
                
                updateticstmt.executeUpdate();
                updateticstmt.close();
            }
        }
        
        con.commit(); 
        
    } catch(Exception e) {
        if(con != null) {
            try {
                con.rollback();  
            } catch(SQLException ex) {
                ex.printStackTrace();
            }
        }
        e.printStackTrace();
        throw e;
    }
    finally {
    	if(rs != null) { try { rs.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	if(selectStmt != null) { try { selectStmt.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	if(updatestmt != null) { try { updatestmt.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	if(updateticstmt != null) { try { updateticstmt.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	if(con != null) { try { con.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	}
}
*/

/*public void updateTblSeats(HttpServletRequest request,String moviename_seat ,String goldSeatsStr,String  silverSeatsStr,java.sql.Date dateofshow ,String [] slotval )throws ServletException, IOException, SQLException 
	{
	
	con = getDBCon();
    con.setAutoCommit(false);
	
	Connection con = null;
	PreparedStatement updatestmt = null;
	PreparedStatement updateticstmt = null;
	PreparedStatement oldinfostmt = null;
	int results = 0;
	int ticresults =0;
	ResultSet rs = null;
	HttpSession ssnuser = request.getSession(false);
	int goldcount =0;
	int silvercount=0;
	if(goldSeatsStr !=null && !goldSeatsStr.isEmpty()) {
		String[] splitgold =goldSeatsStr.split(",");
		goldcount=splitgold.length ;
	}
	if(silverSeatsStr !=null && !silverSeatsStr.isEmpty()) {
		String[] splitsilver =silverSeatsStr.split(",");
		 silvercount=splitsilver.length;
	}

	 List<java.sql.Date> showdates =(List<java.sql.Date>) ssnuser.getAttribute("showDatesList");
	
			try {
				con = getDBCon();
				
				for(java.sql.Date dateofshow1 : showdates)
				{
					
					
				for(String slot: slotval) {
					
					oldinfostmt= con.prepareStatement("select goldseatsbooked , silverseatsbooked,goldavailseats,silveravailseats from tblseatsbooked where moviename=? and dateofshow=? and slotofshow=? ");
					oldinfostmt.setString(1, moviename_seat);
					oldinfostmt.setDate(2,dateofshow );
					oldinfostmt.setString(3, slot);
					rs =oldinfostmt.executeQuery();
					
					
					updatestmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked=? , silverseatsbooked=? ,goldavailseats=50-?,silveravailseats=50-? where moviename=? and dateofshow=? and slotofshow=?");

					updatestmt.setString(1, goldSeatsStr);
					updatestmt.setString(2, silverSeatsStr);
					updatestmt.setInt(3, goldcount);
					updatestmt.setInt(4, silvercount);
					updatestmt.setString(5, moviename_seat);
					updatestmt.setDate(6,dateofshow );
					updatestmt.setString(7, slot);
					
				
					results = updatestmt.executeUpdate();

				
				}
				
				  if(results > 0) {
			            String name = (String) ssnuser.getAttribute("fullname");
			            long contactinfo = (Long) ssnuser.getAttribute("contact");
			            String mail = (String) ssnuser.getAttribute("em");
			            int totalprice = (int) ssnuser.getAttribute("totalprice");
			            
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
			                updateticstmt.setDate(7, dateofshow);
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
						updatestmt.close(); 
					}
					if (con != null) {
						con.close();
					}
				}
			
			if(results >0 ) {
				updateticstmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked=? , silverseatsbooked=? ,goldavailseats=50-?,silveravailseats=50-? where moviename=? and dateofshow=? and slotofshow=?");

				updateticstmt.setString(1, goldSeatsStr);
				updateticstmt.setString(2, silverSeatsStr);
				updateticstmt.setInt(3, goldcount);
				updateticstmt.setInt(4, silvercount);
				updateticstmt.setString(5, moviename_seat);
				updateticstmt.setDate(7,showDate );
				updateticstmt.setString(8, slotval[j]);
				
				ticresults = updateticstmt.executeUpdate();

			}
	}

*/










}


















/*public void insertTblticket(String moviename , String username, long contact ,String emailid , int goldseatsbooked , int silverseatsbooked ,java.sql.Date startDate,java.sql.Date endDate ,  Boolean sarr[] ,String slotval[] , Long goldprice, Long silverprice ) {
	HttpSession ssnuser = request.getSession(false);
     String name =ssnuser.getAttribute("fullname");
     long contactinfo= ssnuser.getAttribute("contact");
     String mail = ssnuser.getAttribute("em");
     
     Connection con =null;
     PreparedStatement ticstmt = null;
     
     
}*/



//ticket work 


		
	     
		/*public void updateTblSeats(String moviename_seat ,String []goldSeatIds,String [] silverSeatIds,java.sql.Date startDate,java.sql.Date endDate,Boolean sarr[] ,String slotval[],Long goldprice, Long silverprice)throws ServletException, IOException, SQLException {
			*/
/*
public void updateTblSeats(String moviename_seat ,String goldSeatsStr,String  silverSeatsStr)throws ServletException, IOException, SQLException {
	
			Connection con = null;
			PreparedStatement updatestmt = null;
			PreparedStatement ticstmt = null;
			int[] results = null;
		
		try { */
		 /*    LocalDate sDate = startDate.toLocalDate();
		     LocalDate eDate = endDate.toLocalDate();
		     LocalDate allDates = sDate;
             long daysDifference = ChronoUnit.DAYS.between(sDate, eDate);
            
             List<java.sql.Date> showDatesList = new ArrayList<>();
             for(int i=0 ; i<=daysDifference ; i++)
             {
            	showDatesList.add(java.sql.Date.valueOf(allDates));
            	allDates = allDates.plusDays(1);
             }
            */
           
            
			/*	int ttlgoldseats=50;
				int ttlsilverseats=50;
				
				String goldSeatsStr = (goldSeatIds != null && goldSeatIds.length > 0) 
						? String.join(",", goldSeatIds) : "";

				String silverSeatsStr = (silverSeatIds != null && silverSeatIds.length > 0) 
						? String.join(",", silverSeatIds) : "";*/

				/* int goldcount = (goldSeatIds != null ) ? goldSeatIds.length:0;
				    int silvercount = (silverSeatIds != null ) ? silverSeatIds.length:0;*/
				 
				  /*  int goldavailseats = ttlgoldseats - goldcount;
				    int silveravailseats = ttlsilverseats - silvercount;
*/
	
				    
	
		
				   /* for(java.sql.Date showDate : showDatesList)
				    {
			
				    	for(int j =0 ; j<sarr.length ; j++) 
				    	{
				    		if(sarr[j]==true )
				    		{*/
		/*	con = getDBCon();
				    			updatestmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked=? , silverseatsbooked=? where moviename=?");
        		
        			
				    			updatestmt.setString(1, goldSeatsStr);
				    			updatestmt.setString(2, silverSeatsStr);
				    			updatestmt.setString(3, moviename_seat);

        		
        			
				    			updatestmt.addBatch();
				    			 results = updatestmt.executeBatch();
        	*/		
        			/*
				    		}
			
				    	}
				    }
       	*/
	
	
	/*	}
        	catch(Exception e) {
        		e.printStackTrace();
        	}finally {
 
        		if (updatestmt != null) { 
        			updatestmt.close(); 
        		}
        		if (con != null) {
        			con.close();
        		}
        	}*/
		
		/*if (movieRows > 0 && categoriesStr != null && !categoriesStr.trim().isEmpty()) {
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
        }*/
		
	/*	if(results != null) {
			try {
				HttpSession ssnuser = request.getSession(false);
			     String name =ssnuser.getAttribute("fullname");
			     long contactinfo= ssnuser.getAttribute("contact");
			     String mail = ssnuser.getAttribute("em");
			     
			     
			     LocalDate sDate = startDate.toLocalDate();
			     LocalDate eDate = endDate.toLocalDate();
			     LocalDate allDates = sDate;
	             long daysDifference = ChronoUnit.DAYS.between(sDate, eDate);
	            
	             List<java.sql.Date> showDatesList = new ArrayList<>();
	             for(int i=0 ; i<=daysDifference ; i++)
	             {
	            	showDatesList.add(java.sql.Date.valueOf(allDates));
	            	allDates = allDates.plusDays(1);
	             }
			     
	             String goldSeatsStr = (goldSeatIds != null && goldSeatIds.length > 0) 
							? String.join(",", goldSeatIds) : "";

					String silverSeatsStr = (silverSeatIds != null && silverSeatIds.length > 0) 
							? String.join(",", silverSeatIds) : "";
							
	             
			     for(java.sql.Date showDate : showDatesList)
				    {
			
				    	for(int j =0 ; j<sarr.length ; j++) 
				    	{
				    		if(sarr[j]==true )
				    		{
			     ticstmt = con.prepareStatement("insert into tblticket(moviename,unm,mob,emailid,goldseatsbooked,silverseatsbooked,dateofshow,slots,totalprice) values(?,?,?,?,?,?,?,?,?) ");
			     ticstmt.setString(1,moviename_seat);
			     ticstmt.setString(2,name);
			     ticstmt.setLong(3, contactinfo);
			     ticstmt.setString(4,mail);
			     ticstmt.setString(5,goldSeatsStr);
			     ticstmt.setString(6,silverSeatsStr);
			     ticstmt.setDate(6,showDate );
			     ticstmt.setString(9, slotval[j]);
			     ticstmt.setInt(9, totalprice);
				    		}}}
			     
			    
*/			     
			     
			/*}catch(Exception e) {
        		e.printStackTrace();
        	}finally {
 
        		if (updatestmt != null) { 
        			updatestmt.close(); 
        		}
        		if (con != null) {
        			con.close();
        		}
        	}
			
		     
		}

			
		}*/



		
		
		
		
			

	













//public void displaymovies() {
//Connection con =getDBCon();
//  try {
//      PreparedStatement stmt = con.prepareStatement("select * from tblmovies");
//      ResultSet rset = stmt.executeQuery();
//      
//      while(rset.next())//it read current record and record pointer moves to next record
//      {
//      	Long movieid;
//      	String moviename ;
//      	String stars;
//      	String startdate ;
//      	String enddate ;
//      	String slot912;
//      	String slot1215 ;
//      	String slot1518;
//      	String slot1821 ;
//      	Long goldprice;
//      	Long silverprice;
//      	String imagename;
//      	String language;
//      	
//      	movieid=rset.getLong("movieid");
//      	moviename=rset.getString("moviename");
//      	stars=rset.getString("stars");
//      	startdate=rset.getString("startdate");
//      	enddate=rset.getString("enddate");
//      	slot912=rset.getString("slot912");
//      	slot1215=rset.getString("slot1215");
//      	slot1518=rset.getString("slot1518");
//      	slot1821=rset.getString("slot1821");
//      	goldprice=rset.getLong("goldprice");
//      	silverprice=rset.getLong("silverprice");
//      	imagename=rset.getString("imagename");
//      	language=rset.getString("language");
//          
//
//          
//
//      }
//      con.close();
//  } catch (SQLException e) {
//      e.printStackTrace();
//  }
//}

/*try {
con = getDBCon();
datestmt = con.prepareStatement("select * from tblmovies where ")
}catch(SQLException e) {
e.printStackTrace();
}*/

/*SELECT *
FROM your_table
WHERE date_column BETWEEN TO_DATE('2024-01-01', 'YYYY-MM-DD') AND TO_DATE('2024-01-31', 'YYYY-MM-DD');*/


/*public boolean insertMovieWithSeats(
    int movieId, String movieName, int star, 
    java.sql.Date startDate, java.sql.Date endDate,
    boolean slot912, boolean slot1215, boolean slot1518, boolean slot1821,
    int goldPrice, int silverPrice, String imageName, String language, 
    String categoriesStr, int goldSeatsBooked, int silverSeatsBooked) {
    
    Connection con = null;
    PreparedStatement movieStmt = null;
    PreparedStatement categoryStmt = null;
    PreparedStatement seatStmt = null;
    
    try {
        con = getDBCon();
        con.setAutoCommit(false);
        
        //Insert movie
        movieStmt = con.prepareStatement(
            "INSERT INTO tblmovies VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)");
        movieStmt.setInt(1, movieId);
        movieStmt.setString(2, movieName);
        movieStmt.setInt(3, star);
        movieStmt.setDate(4, startDate);
        movieStmt.setDate(5, endDate);
        movieStmt.setString(6, String.valueOf(slot912));
        movieStmt.setString(7, String.valueOf(slot1215));
        movieStmt.setString(8, String.valueOf(slot1518));
        movieStmt.setString(9, String.valueOf(slot1821));
        movieStmt.setInt(10, goldPrice);
        movieStmt.setInt(11, silverPrice);
        movieStmt.setString(12, imageName);
        movieStmt.setString(13, language);
        
        int movieRows = movieStmt.executeUpdate();
        
        //Insert categories
        if (movieRows > 0 && categoriesStr != null && !categoriesStr.trim().isEmpty()) {
            String[] categories = categoriesStr.split(",");
            categoryStmt = con.prepareStatement(
                "INSERT INTO tblmoviecategories (movieid, category) VALUES (?, ?)");
            
            for (String category : categories) {
                category = category.trim();
                if (!category.isEmpty()) {
                    categoryStmt.setInt(1, movieId);
                    categoryStmt.setString(2, category);
                    categoryStmt.addBatch();
                }
            }
            categoryStmt.executeBatch();
        }
        
        // Insert seats for enabled slots
        if (movieRows > 0) {
            boolean[] slots = {slot912, slot1215, slot1518, slot1821};
            String[] slotNames = {"slot912", "slot1215", "slot1518", "slot1821"};
            
            seatStmt = con.prepareStatement(
                "INSERT INTO tblseatsbooked " +
                "(movieid, ttlgoldseats, ttlsilverseats, goldseatsbooked, silverseatsbooked, " +
                "dateofshow, goldavailseats, silveravailseats, slotofshow) " +
                "VALUES (?,?,?,?,?,?,?,?,?)");
            
            for (int i = 0; i < 4; i++) {
                if (slots[i]) {
                    seatStmt.setInt(1, movieId);
                    seatStmt.setInt(2, 50); // ttlgoldseats
                    seatStmt.setInt(3, 50); // ttlsilverseats
                    seatStmt.setInt(4, goldSeatsBooked);
                    seatStmt.setInt(5, silverSeatsBooked);
                    seatStmt.setDate(6, startDate);
                    seatStmt.setInt(7, 50 - goldSeatsBooked); // goldavailseats
                    seatStmt.setInt(8, 50 - silverSeatsBooked); // silveravailseats
                    seatStmt.setString(9, slotNames[i]);
                    seatStmt.addBatch();
                }
            }
            seatStmt.executeBatch();
        }
        
        con.commit();
        return true;
        
    } catch (Exception e) {
        if (con != null) {
            try { con.rollback(); } catch (Exception ignored) {}
        }
        e.printStackTrace();
        return false;
        
    } finally {
        try {
            if (seatStmt != null) seatStmt.close();
            if (categoryStmt != null) categoryStmt.close();
            if (movieStmt != null) movieStmt.close();
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        } catch (Exception ignored) {}
    }
}
*/

/*
public void insertIntoMovies(int movieid, String moviename , String stars, String startdate , String enddate 
		, String slot912, String slot1215 ,String slot1518,String slot1821 ,
		int goldprice,int silverprice, String imagename, String language)
{
//	LinkedList<insertMovie> list = LinkedList<insertMovie>();
	DBHandler db = new DBHandler();
	Connection con = db.getDBCon();
	PreparedStatement stmt = null ;
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyy");
	LocalDate desiredstartDate = LocalDate.parse(startdate,formatter);
	LocalDate desiredendDate = LocalDate.parse(enddate,formatter);
	
	String formattedStartDate = desiredstartDate.format(formatter);
	String formattedEndDate = desiredendDate.format(formatter);
	
	try{
		stmt = con.prepareStatement("insert into tblmovies values(?,?,?,?,?,?,?,?,?,?,?,?,?)");
		
		stmt.setInt(1,movieid);
		stmt.setString(2,moviename);
		stmt.setString(3,stars);
		stmt.setString(4,formattedStartDate);
		stmt.setString(5,formattedEndDate);
		stmt.setString(6,slot912);
		stmt.setString(7,slot1215);
		stmt.setString(8,slot1518);
		stmt.setString(9,slot1821);
		stmt.setInt(10,goldprice);
		stmt.setInt(11,silverprice);
		stmt.setString(12,imagename);
		stmt.setString(13,language);
		
		int rs = stmt.executeUpdate();
		
		stmt.close();
		con.close();
		
		
}
	
	catch(SQLException e){
		e.printStackTrace();
	}
	
}*/
/*if(goldcount>0 && goldSeatIds!=null ){
for (int i = 0; i < goldSeatIds.length; i++) {
	goldseatsbooked= Integer.parseInt(goldSeatIds[i]);
	sstmt.setInt(4, goldseatsbooked);
}
}
if(silvercount>0 && silverSeatIds != null ){
for (int i = 0; i < silverSeatIds.length; i++) {
	silverseatsbooked= Integer.parseInt(silverSeatIds[i]);
	sstmt.setInt(5, silverseatsbooked);
}
}*/

/*sstmt.setInt(2, ttlgoldseats);
sstmt.setInt(3, ttlsilverseats);*/
/*sstmt.setDate(6,showDate );
sstmt.setInt(7, goldavailseats);
sstmt.setInt(8, silveravailseats);
sstmt.setString(9, slotval[j]);*/


// j should run tb tk jb tk dates h ,,,, coz dates h toh slots h ,,, can go for 2 loops




/* String name = (String) ssnuser.getAttribute("fullname");
 Long contactinfoObj = (Long) ssnuser.getAttribute("contact"); 
 String mail = (String) ssnuser.getAttribute("em");
 Integer totalpriceObj = (Integer) ssnuser.getAttribute("totalprice");*/
 
 
/* HttpSession ssnuser = request.getSession(false);*/
/* if (name != null && contactinfoObj !=null && mail !=null && totalpriceObj !=null ) {*/
/*        String name =(name != null)? (String) ssnuser.getAttribute("fullname") : "n/a";
     Long contactinfoObj = (contactinfoObj !=null)?(Long) ssnuser.getAttribute("contact"):0L;
     String mail =(mail !=null)? (String) ssnuser.getAttribute("em"):;
     Integer totalpriceObj = (Integer) ssnuser.getAttribute("totalprice");

     long contactinfo = (contactinfoObj != null) ? contactinfoObj.longValue() : 0L;
     int totalprice = (totalpriceObj != null) ? totalpriceObj.intValue() : 0;
*/
    
/* }*/
     
   /*  HttpSession ssnuser = request.getSession(false); 
    
     String name = "n/a";
     Long contactinfoObj = 0L;
     String mail = "n/a";
     Integer totalpriceObj = 0;

  
     if (ssnuser != null) {
         Object nameObj = ssnuser.getAttribute("fullname");
         name = (nameObj != null) ? (String) nameObj : "n/a";

         Object contactObj = ssnuser.getAttribute("contact");
         contactinfoObj = (contactObj != null) ? (Long) contactObj : 0L;

         Object mailObj = ssnuser.getAttribute("em");
         mail = (mailObj != null) ? (String) mailObj : "n/a";

         Object priceObj = ssnuser.getAttribute("totalprice");
         totalpriceObj = (priceObj != null) ? (Integer) priceObj : 0;
     }

     long contactinfo = contactinfoObj;
     int totalprice = totalpriceObj;*/


//for updation of tblseatsbooked

/*if(movieRows>0) {
	String moviename_seat=moviename;
       
 
    try {
    	updateTblSeats(moviename_seat, null, null);
    } catch (Exception e) {
        e.printStackTrace();
    }
}*/

//for ticket 
//String moviename , String username, long contact ,String emailid , int goldseatsbooked 
//, int silverseatsbooked ,java.sql.Date startDate,java.sql.Date endDate ,  Boolean sarr[] ,String slotval[] , Long goldprice, Long silverprice 

/*  if (movieRows > 0 ) {
   
	long gp = goldprice;
	long sp = silverprice;
	long totalprice = gp+
	ticstmt = con.prepareStatement(
        "INSERT INTO tblticket (totalprice) VALUES (?)");
    
    for (String category : categories) {
        category = category.trim();
        if (!category.isEmpty()) {
            categoryStmt.setString(1, moviename);
            categoryStmt.setString(2, category);
            categoryStmt.addBatch();
        }
    }
    categoryStmt.executeBatch();
}*/

//update

/*	if(ticresults != null) {
		try {
        	updateTblSeats(moviename_seat, goldSeatsStr, silverSeatsStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
	}*/
/* try {
response.sendRedirect
updateTblSeats(moviename_seat, goldSeatsStr, silverSeatsStr);
} catch (Exception e) {
e.printStackTrace();
}*/

/*}*/

/* finally {

if (categoryStmt != null) { try { categoryStmt.close(); } catch (SQLException e) { e.printStackTrace(); } }
if (stmt != null) { try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); } }
if (con != null) { try { con.close(); } catch (SQLException e) { e.printStackTrace(); } }
}*/


/*	con = getDBCon() ;*/
/*	PreparedStatement ticstmt = null;*/
 //make cookie
/*int ticin=0;*/
/*boolean booking =(goldSeatIds!=null || silverSeatIds!=null);*/
/*    Cookie gold = new Cookie("goldSeatsStr",goldSeatsStr);
Cookie silver = new Cookie("silverSeatsStr",silverSeatsStr);*/
 /* ssnuser.setAttribute("showDatesList", showDatesList);
ssnuser.setAttribute("slotval", slotval);*/

/*shows = sstmt.executeUpdate();*/



/* if(booking) {
		//for ticket 
	    //String moviename , String username, long contact ,String emailid , int goldseatsbooked 
	    //, int silverseatsbooked ,java.sql.Date startDate,java.sql.Date endDate ,  Boolean sarr[] ,String slotval[] , Long goldprice, Long silverprice 
		
		
	     String name =(String)ssnuser.getAttribute("fullname");
	     long contactinfo= (Long)ssnuser.getAttribute("contact");
	     String mail =(String) ssnuser.getAttribute("em");
	    int totalprice = (int) ssnuser.getAttribute("totalprice");
	    
		ticstmt = con.prepareStatement("insert into tblticket(moviename,unm,mob,emailid,goldseatsbooked,silverseatsbooked,dateofshow,slots,totalprice) values(?,?,?,?,?,?,?,?,?)");
		 ticstmt.setString(1,moviename_seat);
	     ticstmt.setString(2,name);
	     ticstmt.setLong(3, contactinfo);
	     ticstmt.setString(4,mail);
	     ticstmt.setString(5,goldSeatsStr);
	     ticstmt.setString(6,silverSeatsStr);
	     ticstmt.setDate(7,showDate );
	     ticstmt.setString(8, slotval[j]);
	     ticstmt.setInt(9, totalprice);
	     
	     ticstmt.addBatch();
		 ticin = ticstmt.executeUpdate();
		
	}*/
/*if (seatin != null && ticin >0 ) {*/
	/* response.sendRedirect(request.getContextPath()+"/seats?showDate="+showDate+"+&slotval=+"+slotval[j]+"");
	 */













/*package bookmyshow;


import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import java.time.temporal.ChronoUnit;
import bookmyshow.insertMovie;
import oracle.jdbc.pool.OracleDataSource;

public class DBHandler{
	
		PreparedStatement stmt = null;
		Connection con = null;
		
		public Connection getDBCon(){
			
			try{
				OracleDataSource ods = new OracleDataSource();
				ods.setURL("jdbc:oracle:thin:@localhost:1521:xe");
				con = ods.getConnection("book","icsd");
			}catch(SQLException e){
				e.printStackTrace();
			}
			return con;
		}
		
		public boolean isValidAdmin(String strUnm,String strPwd) {
			boolean result = false;
			Connection con = getDBCon();
			PreparedStatement stmt ;
			try {
				stmt = con.prepareStatement("select * from showadmin where username=? and password=?");
				stmt.setString(1, strUnm);
				stmt.setString(2, strPwd);
				
				ResultSet rs = stmt.executeQuery();
				if(rs.next()) {
					result=true;
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return result;
		}
		
		public boolean isValidUser(String strEmail,String strPwd) {
			boolean result = false;
			Connection con = getDBCon();
			PreparedStatement stmt ;
			try {
				stmt = con.prepareStatement("select * from showuser where email=? and password=?");
				stmt.setString(1, strEmail);
				stmt.setString(2, strPwd);
				
				ResultSet rs = stmt.executeQuery();
				if(rs.next()) {
					result=true;
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return result;
		}
		
		
		public List<insertMovie> getTblMovies() throws SQLException {
		    List<insertMovie> movieList = new LinkedList<insertMovie>();
		    Connection con = null;
		    PreparedStatement pstmt = null;
		    ResultSet rs = null;
		    
		    try {
		        con = getDBCon(); 
		       
		      // pstmt = con.prepareStatement("select * from tblmovies m FULL OUTER JOIN tblmoviecategories t on m.movieid = t.movieid");
		        pstmt = con.prepareStatement("select * from tblmovies ");
		     //   pstmt.setInt(1, catid);
		        rs = pstmt.executeQuery();
		        
		        while (rs.next()) {
		            movieList.add(new insertMovie(
		                rs.getLong("movieid"),
		                rs.getString("moviename"), 
		                rs.getString("stars"), 
		                rs.getString("startdate"), 
		                rs.getString("enddate"), 
		                rs.getString("slot912"), 
		                rs.getString("slot1215"), 
						rs.getString("slot1518"), 
						rs.getString("slot1821"), 
						rs.getLong("goldprice"), 
						rs.getLong("silverprice"), 
						rs.getString("imagename"), 
						rs.getString("language"),
						rs.getString("category")

		            ));
		        }
		        rs.close();
		        pstmt.close();
		        con.close();
		    } 
		    
		    catch (SQLException e) {
		        e.printStackTrace();
		    } 
		 
		    return movieList;
		}
		
		public List<insertMovie> getTblLanguages(String language) throws SQLException {
		    List<insertMovie> langList = new LinkedList<insertMovie>();
		    Connection con = null;
		    PreparedStatement pstmt = null;
		    ResultSet rs = null;
		    
		    try {
		        con = getDBCon(); 
		       
		       // pstmt = con.prepareStatement("select * from tblmovies m FULL OUTER JOIN tblmoviecategories t on m.movieid = t.movieid where language=?");
		        
		        pstmt = con.prepareStatement("select * from tblmovies where language=? ");
		        pstmt.setString(1, language);
		        rs = pstmt.executeQuery();
		        
		        while (rs.next()) {
		        	langList.add(new insertMovie(
		                rs.getLong("movieid"),
		                rs.getString("moviename"), 
		                rs.getString("stars"), 
		                rs.getString("startdate"), 
		                rs.getString("enddate"), 
		                rs.getString("slot912"), 
		                rs.getString("slot1215"), 
						rs.getString("slot1518"), 
						rs.getString("slot1821"), 
						rs.getLong("goldprice"), 
						rs.getLong("silverprice"), 
						rs.getString("imagename"), 
						rs.getString("language"),
						rs.getString("category")

		            ));
		        }
		        rs.close();
		        pstmt.close();
		        con.close();
		    } 
		    
		    catch (SQLException e) {
		        e.printStackTrace();
		    } 
		 
		    return langList;
		}
		
		public List<insertMovie> getTblCat(String category) throws SQLException {
		    List<insertMovie> catList = new LinkedList<insertMovie>();
		    Connection con = null;
		    PreparedStatement pstmt = null;
		    ResultSet rs = null;
		    
		    try {
		        con = getDBCon(); 
		       
		       // pstmt = con.prepareStatement("select * from tblmovies m FULL OUTER JOIN tblmoviecategories t on m.movieid = t.movieid where language=?");
		        
		        pstmt = con.prepareStatement("select * from tblmovies where language=? ");
		        pstmt.setString(1, language);
		        rs = pstmt.executeQuery();
		        
		        while (rs.next()) {
		        	langList.add(new insertMovie(
		                rs.getLong("movieid"),
		                rs.getString("moviename"), 
		                rs.getString("stars"), 
		                rs.getString("startdate"), 
		                rs.getString("enddate"), 
		                rs.getString("slot912"), 
		                rs.getString("slot1215"), 
						rs.getString("slot1518"), 
						rs.getString("slot1821"), 
						rs.getLong("goldprice"), 
						rs.getLong("silverprice"), 
						rs.getString("imagename"), 
						rs.getString("language"),
						rs.getString("category")

		            ));
		        }
		        rs.close();
		        pstmt.close();
		        con.close();
		    } 
		    
		    catch (SQLException e) {
		        e.printStackTrace();
		    } 
		 
		    return langList;
		}

		public List<insertMovie> getTblcategory(String category) throws SQLException {
		    List<insertMovie> catList = new LinkedList<insertMovie>();
		    Connection con = getDBCon();
		    PreparedStatement pstmt = con.prepareStatement("SELECT m.movieid, m.moviename, m.stars, m.startdate, m.enddate, m.slot912, m.slot1215, m.slot1518, m.slot1821, m.goldprice, m.silverprice, m.imagename, m.language, m.category FROM tblmovies m JOIN tblmoviecategories t ON m.moviename = t.moviename WHERE t.category = ?");
		    pstmt.setString(1, category);
		    ResultSet rs = pstmt.executeQuery();
		    while (rs.next()) {
		        catList.add(new insertMovie(rs.getLong("movieid"), rs.getString("moviename"), rs.getString("stars"), rs.getString("startdate"), rs.getString("enddate"), rs.getString("slot912"), rs.getString("slot1215"), rs.getString("slot1518"), rs.getString("slot1821"), rs.getLong("goldprice"), rs.getLong("silverprice"), rs.getString("imagename"), rs.getString("language"), rs.getString("category")));
		    }
		    rs.close();
		    pstmt.close();
		    con.close();
		    return catList;
		}
		
		
		public List<insertMovie> getTblcategory(String category) throws SQLException {
		    List<insertMovie> catList = new LinkedList<insertMovie>();
		    Connection con = null;
		    PreparedStatement pstmt = null;
		    ResultSet rs = null;
		    
		    try {
		        con = getDBCon(); 
		     //  String sql =" select m.movieid,m.moviename,m.stars,m.startdate,m.enddate,m.slot912," + 
			 //      		" m.slot1215,m.slot1518,m.slot1821,m.goldprice,m.silverprice,m.imagename,m.language," + 
			 //      		" t.category   from tblmovies m  JOIN tblmoviecategories t " + 
			 //      		" on m.moviename = t.moviename  where t.category=?";
		        pstmt = con.prepareStatement("select * from tblmovies m FULL OUTER JOIN tblmoviecategories t on m.movieid = t.movieid where category=?");
		       
		     //  System.out.println("sql query :"+sql);
		      // pstmt = con.prepareStatement(sql);
		       
		        pstmt.setString(1, category);
		      //  System.out.println("Executing query with category: " + category); 
		        
		        rs = pstmt.executeQuery();
		        
		        while (rs.next()) {
		        	catList.add(new insertMovie(
		                rs.getLong("movieid"),
		                rs.getString("moviename"), 
		                rs.getString("stars"), 
		                rs.getString("startdate"), 
		                rs.getString("enddate"), 
		                rs.getString("slot912"), 
		                rs.getString("slot1215"), 
						rs.getString("slot1518"), 
						rs.getString("slot1821"), 
						rs.getLong("goldprice"), 
						rs.getLong("silverprice"), 
						rs.getString("imagename"), 
						rs.getString("language"),
						rs.getString("category")

		            ));
		        }
		        System.out.println("Records found: " + catList.size());
		        rs.close();
		        pstmt.close();
		        con.close();
		    } 
		    
		    catch (SQLException e) {
		    	  System.err.println("SQL Error: " + e.getMessage());
		        e.printStackTrace();
		    } 
		 
		    return catList;
		}
		
		
		
		
		public List<insertMovie> getTblMoviesbyimage(String imagename) throws SQLException {
		    List<insertMovie> lst = new LinkedList<insertMovie>();
		    Connection con = null;
		    PreparedStatement pstmt = null;
		    ResultSet rs = null;
		    
		    try {
		        con = getDBCon(); 
		       
		       pstmt = con.prepareStatement("SELECT * FROM tblmovies m FULL OUTER JOIN tblmoviecategories t ON m.moviename = t.moviename WHERE imagename=?");
		       pstmt.setString(1,imagename);
		        rs = pstmt.executeQuery();
		        
		        while (rs.next()) {
		            lst.add(new insertMovie(
		                rs.getLong("movieid"),
		                rs.getString("moviename"), 
		                rs.getString("stars"), 
		                rs.getString("startdate"), 
		                rs.getString("enddate"), 
		                rs.getString("slot912"), 
		                rs.getString("slot1215"), 
						rs.getString("slot1518"), 
						rs.getString("slot1821"), 
						rs.getLong("goldprice"), 
						rs.getLong("silverprice"), 
						rs.getString("imagename"), 
						rs.getString("language"),
						rs.getString("category")

		            ));
		        }
		        rs.close();
		        pstmt.close();
		        con.close();
		    } 
		    
		    catch (SQLException e) {
		        e.printStackTrace();
		    } 
		 
		    return lst;
		}
		
		public void insertTblmovies(HttpServletRequest request,HttpServletResponse response,String moviename, String star,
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
		
		    int movieRows=0;
		    
		    
		    try {
		    	 con = getDBCon();
		       con.setAutoCommit(false);
		        String sql="insert into tblmovies(moviename,stars,startDate,endDate,slot912,slot1215,slot1518,slot1821,goldprice,silverprice,imagename,language,category) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
		        stmt = con.prepareStatement(sql);
		        
		     
		        stmt.setString(1,moviename);
		        stmt.setString(2,star);
		        stmt.setDate(3,startDate);
		        stmt.setDate(4,endDate);
		        stmt.setString(5,slot912_db);
		        stmt.setString(6,slot1215_db);
		        stmt.setString(7,slot1518_db);
		        stmt.setString(8,slot1821_db);
		        stmt.setLong(9,goldprice);
		        stmt.setLong(10,silverprice);
		        stmt.setString(11,imagename);
		        stmt.setString(12,language);
		        stmt.setString(13, categoriesStr);
		         movieRows = stmt.executeUpdate();
		        
		        if (movieRows > 0 && categoriesStr != null && !categoriesStr.trim().isEmpty()) {
		            String[] categories = categoriesStr.split(",");
		            categoryStmt = con.prepareStatement(
		                "insert into tblmoviecategories (moviename, category) values (?, ?)");
		            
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
		     
		        categoryStmt.close();
		        stmt.close();
		        
		    } catch(Exception e) {
		       
		        e.printStackTrace();
		    }
		    
		    
		    
		  //seats
		    if (movieRows > 0) {
		    	con = getDBCon();
		    	String moviename_seat=moviename;
			       
		        Boolean sarr[] = {
		            Boolean.parseBoolean(slot912_db),
		            Boolean.parseBoolean(slot1215_db),
		            Boolean.parseBoolean(slot1518_db),
		            Boolean.parseBoolean(slot1821_db)
		        };
		        String slotval[] = {"slot912", "slot1215", "slot1518", "slot1821"};
		        
		        try {
		           insertSeatbooked(con,request,response,moviename_seat, null, null, startDate, endDate, sarr, slotval);
		           con.commit();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
	    	
	        
	        try {
				
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		    
		}   
		
		
		
		    

		//tblseatsbooked	
		public void insertSeatbooked(Connection con , HttpServletRequest request,HttpServletResponse response,String moviename_seat ,String []goldSeatIds,String [] silverSeatIds,java.sql.Date startDate,java.sql.Date endDate, Boolean sarr[] ,String slotval[]) throws ServletException, IOException, SQLException
	{			
	
	try {
		SecurityCheck.adoSecCheck(request);
		SecurityCheck.udoSecCheck(request);
	} catch (Exception e1) {
		
		e1.printStackTrace();
	}
	
				HttpSession ssnuser = request.getSession(false);
				
				
			
				PreparedStatement sstmt = null;
			
				int[] seatin=null;
				
				String goldSeatsStr= null;
				String silverSeatsStr = null;
				
				
				try { 
			     LocalDate sDate = startDate.toLocalDate();
			     LocalDate eDate = endDate.toLocalDate();
			     
			
	            LocalDate allDates = sDate;
	            long daysDifference = ChronoUnit.DAYS.between(sDate, eDate);
	            
	            List<java.sql.Date> showDatesList = new ArrayList<>();
	            for(int i=0 ; i<=daysDifference ; i++)
	            {
	            	showDatesList.add(java.sql.Date.valueOf(allDates));
	            	allDates = allDates.plusDays(1);
	            	
	            }
	            
	            
					int ttlgoldseats=50;
					int ttlsilverseats=50;
					
				 goldSeatsStr= (goldSeatIds != null&& goldSeatIds.length > 0) 
							? String.join(",", goldSeatIds) : "";

					 silverSeatsStr =(silverSeatIds != null &&silverSeatIds.length > 0) 
							? String.join(",", silverSeatIds) : "";

					 int goldcount =(goldSeatIds != null ) ? goldSeatIds.length:0;
					    int silvercount =(silverSeatIds != null ) ? silverSeatIds.length:0;
					 
					    int goldavailseats = ttlgoldseats - goldcount;
					    int silveravailseats = ttlsilverseats - silvercount;
			
					   
					    ssnuser.setAttribute("showDatesList", showDatesList);		    
		  ssnuser.setAttribute("goldSeatsStr", goldSeatsStr);
		    ssnuser.setAttribute("silverSeatsStr", silverSeatsStr);
		  
		    
			for(java.sql.Date showDate : showDatesList)
			{
				
				for(int j =0 ; j<sarr.length ; j++) 
				{
            		if(sarr[j]==true )
            		{
            		sstmt = con.prepareStatement("insert into tblseatsbooked(moviename,ttlgoldseats,ttlsilverseats,goldseatsbooked,silverseatsbooked,dateofshow,goldavailseats,silveravailseats,slotofshow) values(?,?,?,?,?,?,?,?,?)");
            		
            			sstmt.setString(1, moviename_seat);
            			sstmt.setInt(2, ttlgoldseats);
            			sstmt.setInt(3, ttlsilverseats);
            			sstmt.setString(4, goldSeatsStr);
            			sstmt.setString(5, silverSeatsStr);
            			sstmt.setDate(6,showDate );
            			sstmt.setInt(7, goldavailseats);
            			sstmt.setInt(8, silveravailseats);
            			sstmt.setString(9, slotval[j]);
            			
            			sstmt.addBatch();
            			 seatin = sstmt.executeBatch();
            			
            			 
            			
            		}
            	
            		
            		
            			if (seatin != null  ) {
        				if(con !=null)
        				{
        					con.commit();
        				}
        				
       			}
				
			}
		}
			
				 
		   
           	
		
		
	}
            	catch(Exception e) {
		e.printStackTrace();
	}finally {
     
        if (sstmt != null) { 
            sstmt.close(); 
        }
        if (con != null) {
            con.close();
        }
    	}
				
	
		
		
	
		
	}	



	//update method 
		
		public void updateTblSeats(HttpServletRequest request, String moviename_seat,
		        String goldSeatsStr, String silverSeatsStr, java.sql.Date dateofshow, String[] slotval)
		        throws ServletException, IOException, SQLException {

		    Connection con = null;
		    PreparedStatement selectStmt = null;
		    PreparedStatement updatestmt = null;
		    PreparedStatement updateticstmt = null;
		    ResultSet rs = null;

		    HttpSession ssnuser = request.getSession(false);
		    int goldcount = (goldSeatsStr != null && !goldSeatsStr.isEmpty()) ? goldSeatsStr.split(",").length : 0;
		    int silvercount = (silverSeatsStr != null && !silverSeatsStr.isEmpty()) ? silverSeatsStr.split(",").length : 0;

		    try {
		        con = getDBCon();
		        con.setAutoCommit(false);

		        for (String slot : slotval) {
		            System.out.println(" Updating for slot: " + slot);

		            selectStmt = con.prepareStatement(
		                "SELECT goldseatsbooked, silverseatsbooked, goldavailseats, silveravailseats " +
		                "FROM tblseatsbooked WHERE moviename=? AND dateofshow=? AND slotofshow=?");
		            selectStmt.setString(1, moviename_seat);
		            selectStmt.setDate(2, dateofshow);
		            selectStmt.setString(3, slot);
		            rs = selectStmt.executeQuery();

		            if (!rs.next()) {
		                System.out.println(" No record found in tblseatsbooked for: " + moviename_seat + " | " + slot);
		                continue;
		            }

		            String existingGoldSeats = rs.getString("goldseatsbooked");
		            String existingSilverSeats = rs.getString("silverseatsbooked");
		            int currentGoldAvail = rs.getInt("goldavailseats");
		            int currentSilverAvail = rs.getInt("silveravailseats");

		            existingGoldSeats = (existingGoldSeats != null) ? existingGoldSeats : "";
		            existingSilverSeats = (existingSilverSeats != null) ? existingSilverSeats : "";

		            if (goldcount > currentGoldAvail || silvercount > currentSilverAvail) {
		                System.out.println(" Not enough seats available!");
		                continue;
		            }

		            String finalGoldSeats = existingGoldSeats.isEmpty() ? goldSeatsStr : existingGoldSeats + "," + goldSeatsStr;
		            String finalSilverSeats = existingSilverSeats.isEmpty() ? silverSeatsStr : existingSilverSeats + "," + silverSeatsStr;

		            int newGoldAvail = currentGoldAvail - goldcount;
		            int newSilverAvail = currentSilverAvail - silvercount;

		            updatestmt = con.prepareStatement(
		                "UPDATE tblseatsbooked SET goldseatsbooked=?, silverseatsbooked=?, goldavailseats=?, silveravailseats=? " +
		                "WHERE moviename=? AND dateofshow=? AND slotofshow=?");

		            updatestmt.setString(1, finalGoldSeats);
		            updatestmt.setString(2, finalSilverSeats);
		            updatestmt.setInt(3, newGoldAvail);
		            updatestmt.setInt(4, newSilverAvail);
		            updatestmt.setString(5, moviename_seat);
		            updatestmt.setDate(6, dateofshow);
		            updatestmt.setString(7, slot);

		            int updated = updatestmt.executeUpdate();
		            System.out.println("Rows updated: " + updated);

		            if (updated > 0) {
		                String name = (String) ssnuser.getAttribute("fullname");
		                Long contactinfo = (Long) ssnuser.getAttribute("contact");
		                String mail = (String) ssnuser.getAttribute("em");
		                Integer totalprice = (Integer) ssnuser.getAttribute("totalprice");

		                System.out.println("Inserting ticket for " + name);

		                updateticstmt = con.prepareStatement(
		                    "INSERT INTO tblticket(moviename, unm, mob, emailid, goldseatsbooked, silverseatsbooked, dateofshow, slots, totalprice) VALUES(?,?,?,?,?,?,?,?,?)");

		                updateticstmt.setString(1, moviename_seat);
		                updateticstmt.setString(2, name);
		                updateticstmt.setLong(3, contactinfo);
		                updateticstmt.setString(4, mail);
		                updateticstmt.setString(5, goldSeatsStr);
		                updateticstmt.setString(6, silverSeatsStr);
		                updateticstmt.setDate(7, dateofshow);
		                updateticstmt.setString(8, slot);
		                updateticstmt.setInt(9, totalprice);

		                updateticstmt.executeUpdate();
		            }
		        }

		        con.commit();
		        System.out.println(" Update successful and committed.");

		    } catch (Exception e) {
		        if (con != null) con.rollback();
		        e.printStackTrace();
		    } finally {
		        if (rs != null) rs.close();
		        if (selectStmt != null) selectStmt.close();
		        if (updatestmt != null) updatestmt.close();
		        if (updateticstmt != null) updateticstmt.close();
		        if (con != null) con.close();
		    }
		}	
		
		

public void updateTblSeats(HttpServletRequest request, String moviename_seat, String goldSeatsStr, String silverSeatsStr, 
        java.sql.Date dateofshow, String[] slotval) throws ServletException, IOException, SQLException {
    
    Connection con = null;
    PreparedStatement selectStmt = null;
    PreparedStatement updatestmt = null;
    PreparedStatement updateticstmt = null;
    ResultSet rs = null;
    
    HttpSession ssnuser = request.getSession(false);
    
 
    int goldcount = 0;
    int silvercount = 0;
    
    if(goldSeatsStr != null && !goldSeatsStr.isEmpty()) {
        String[] splitgold = goldSeatsStr.split(",");
        goldcount = splitgold.length;
    }
    if(silverSeatsStr != null && !silverSeatsStr.isEmpty()) {  
        String[] splitsilver = silverSeatsStr.split(",");
        silvercount = splitsilver.length;
    }
    
    try {
        con = getDBCon();
        con.setAutoCommit(false);  
        
        for(String slot : slotval) {
            
        
            selectStmt = con.prepareStatement(
                "SELECT goldseatsbooked, silverseatsbooked, goldavailseats, silveravailseats FROM tblseatsbooked WHERE moviename=? AND dateofshow=? AND slotofshow=?");
            selectStmt.setString(1, moviename_seat);
            selectStmt.setDate(2, dateofshow);
            selectStmt.setString(3, slot);
            rs = selectStmt.executeQuery();
            
            if(!rs.next()) {
                throw new SQLException("not found");
            }
            
         
            String existingGoldSeats = rs.getString("goldseatsbooked");
            String existingSilverSeats = rs.getString("silverseatsbooked");
            int currentGoldAvail = rs.getInt("goldavailseats");
            int currentSilverAvail = rs.getInt("silveravailseats");
            
           
            if(goldcount > currentGoldAvail) {
                throw new SQLException("Not enough gold seats available");
            }
            if(silvercount > currentSilverAvail) {
                throw new SQLException("Not enough silver seats available");
            }
            
            
            String finalGoldSeats = existingGoldSeats;
            if(goldSeatsStr != null && !goldSeatsStr.isEmpty()) {
                if(existingGoldSeats.isEmpty()) {
                    finalGoldSeats = goldSeatsStr;  
                } else {
                    finalGoldSeats = existingGoldSeats + "," + goldSeatsStr;  
                }
            }
            
            String finalSilverSeats = existingSilverSeats;
            if(silverSeatsStr != null && !silverSeatsStr.isEmpty()) {
                if(existingSilverSeats.isEmpty()) {
                    finalSilverSeats = silverSeatsStr;  
                } else {
                    finalSilverSeats = existingSilverSeats + "," + silverSeatsStr;  
                }
            }
       
            int newGoldAvail = currentGoldAvail - goldcount;
            int newSilverAvail = currentSilverAvail - silvercount;
            
            rs.close();
            selectStmt.close();
            
            
            updatestmt = con.prepareStatement(
                "UPDATE tblseatsbooked SET goldseatsbooked=?, silverseatsbooked=?, goldavailseats=?, silveravailseats=? WHERE moviename=? AND dateofshow=? AND slotofshow=?");
            
            updatestmt.setString(1, finalGoldSeats);     
            updatestmt.setString(2, finalSilverSeats);   
            updatestmt.setInt(3, newGoldAvail);           
            updatestmt.setInt(4, newSilverAvail);         
            updatestmt.setString(5, moviename_seat);
            updatestmt.setDate(6, dateofshow);
            updatestmt.setString(7, slot);
            
            int results = updatestmt.executeUpdate();
            updatestmt.close();
            
       
            if(results > 0) {
                String name = (String) ssnuser.getAttribute("fullname");
                Long contactinfo = (Long) ssnuser.getAttribute("contact");
                String mail = (String) ssnuser.getAttribute("em");
                Integer totalprice = (Integer) ssnuser.getAttribute("totalprice");
                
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
                
                updateticstmt.executeUpdate();
                updateticstmt.close();
            }
        }
        
        con.commit(); 
        
    } catch(Exception e) {
        if(con != null) {
            try {
                con.rollback();  
            } catch(SQLException ex) {
                ex.printStackTrace();
            }
        }
        e.printStackTrace();
        throw e;
    }
    finally {
    	if(rs != null) { try { rs.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	if(selectStmt != null) { try { selectStmt.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	if(updatestmt != null) { try { updatestmt.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	if(updateticstmt != null) { try { updateticstmt.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	if(con != null) { try { con.close(); } catch(SQLException e) { e.printStackTrace(); } }
    	}
}


public void updateTblSeats(HttpServletRequest request,String moviename_seat ,String goldSeatsStr,String  silverSeatsStr,java.sql.Date dateofshow ,String [] slotval )throws ServletException, IOException, SQLException 
	{
	
	con = getDBCon();
    con.setAutoCommit(false);
	
	Connection con = null;
	PreparedStatement updatestmt = null;
	PreparedStatement updateticstmt = null;
	PreparedStatement oldinfostmt = null;
	int results = 0;
	int ticresults =0;
	ResultSet rs = null;
	HttpSession ssnuser = request.getSession(false);
	int goldcount =0;
	int silvercount=0;
	if(goldSeatsStr !=null && !goldSeatsStr.isEmpty()) {
		String[] splitgold =goldSeatsStr.split(",");
		goldcount=splitgold.length ;
	}
	if(silverSeatsStr !=null && !silverSeatsStr.isEmpty()) {
		String[] splitsilver =silverSeatsStr.split(",");
		 silvercount=splitsilver.length;
	}

	 List<java.sql.Date> showdates =(List<java.sql.Date>) ssnuser.getAttribute("showDatesList");
	
			try {
				con = getDBCon();
				
				for(java.sql.Date dateofshow1 : showdates)
				{
					
					
				for(String slot: slotval) {
					
					oldinfostmt= con.prepareStatement("select goldseatsbooked , silverseatsbooked,goldavailseats,silveravailseats from tblseatsbooked where moviename=? and dateofshow=? and slotofshow=? ");
					oldinfostmt.setString(1, moviename_seat);
					oldinfostmt.setDate(2,dateofshow );
					oldinfostmt.setString(3, slot);
					rs =oldinfostmt.executeQuery();
					
					
					updatestmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked=? , silverseatsbooked=? ,goldavailseats=50-?,silveravailseats=50-? where moviename=? and dateofshow=? and slotofshow=?");

					updatestmt.setString(1, goldSeatsStr);
					updatestmt.setString(2, silverSeatsStr);
					updatestmt.setInt(3, goldcount);
					updatestmt.setInt(4, silvercount);
					updatestmt.setString(5, moviename_seat);
					updatestmt.setDate(6,dateofshow );
					updatestmt.setString(7, slot);
					
				
					results = updatestmt.executeUpdate();

				
				}
				
				  if(results > 0) {
			            String name = (String) ssnuser.getAttribute("fullname");
			            long contactinfo = (Long) ssnuser.getAttribute("contact");
			            String mail = (String) ssnuser.getAttribute("em");
			            int totalprice = (int) ssnuser.getAttribute("totalprice");
			            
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
			                updateticstmt.setDate(7, dateofshow);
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
						updatestmt.close(); 
					}
					if (con != null) {
						con.close();
					}
				}
			
			if(results >0 ) {
				updateticstmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked=? , silverseatsbooked=? ,goldavailseats=50-?,silveravailseats=50-? where moviename=? and dateofshow=? and slotofshow=?");

				updateticstmt.setString(1, goldSeatsStr);
				updateticstmt.setString(2, silverSeatsStr);
				updateticstmt.setInt(3, goldcount);
				updateticstmt.setInt(4, silvercount);
				updateticstmt.setString(5, moviename_seat);
				updateticstmt.setDate(7,showDate );
				updateticstmt.setString(8, slotval[j]);
				
				ticresults = updateticstmt.executeUpdate();

			}
	}












}


















public void insertTblticket(String moviename , String username, long contact ,String emailid , int goldseatsbooked , int silverseatsbooked ,java.sql.Date startDate,java.sql.Date endDate ,  Boolean sarr[] ,String slotval[] , Long goldprice, Long silverprice ) {
	HttpSession ssnuser = request.getSession(false);
     String name =ssnuser.getAttribute("fullname");
     long contactinfo= ssnuser.getAttribute("contact");
     String mail = ssnuser.getAttribute("em");
     
     Connection con =null;
     PreparedStatement ticstmt = null;
     
     
}



//ticket work 


		
	     
		public void updateTblSeats(String moviename_seat ,String []goldSeatIds,String [] silverSeatIds,java.sql.Date startDate,java.sql.Date endDate,Boolean sarr[] ,String slotval[],Long goldprice, Long silverprice)throws ServletException, IOException, SQLException {
			

public void updateTblSeats(String moviename_seat ,String goldSeatsStr,String  silverSeatsStr)throws ServletException, IOException, SQLException {
	
			Connection con = null;
			PreparedStatement updatestmt = null;
			PreparedStatement ticstmt = null;
			int[] results = null;
		
		try { 
		     LocalDate sDate = startDate.toLocalDate();
		     LocalDate eDate = endDate.toLocalDate();
		     LocalDate allDates = sDate;
             long daysDifference = ChronoUnit.DAYS.between(sDate, eDate);
            
             List<java.sql.Date> showDatesList = new ArrayList<>();
             for(int i=0 ; i<=daysDifference ; i++)
             {
            	showDatesList.add(java.sql.Date.valueOf(allDates));
            	allDates = allDates.plusDays(1);
             }
            
           
            
				int ttlgoldseats=50;
				int ttlsilverseats=50;
				
				String goldSeatsStr = (goldSeatIds != null && goldSeatIds.length > 0) 
						? String.join(",", goldSeatIds) : "";

				String silverSeatsStr = (silverSeatIds != null && silverSeatIds.length > 0) 
						? String.join(",", silverSeatIds) : "";

				 int goldcount = (goldSeatIds != null ) ? goldSeatIds.length:0;
				    int silvercount = (silverSeatIds != null ) ? silverSeatIds.length:0;
				 
				    int goldavailseats = ttlgoldseats - goldcount;
				    int silveravailseats = ttlsilverseats - silvercount;

	
				    
	
		
				    for(java.sql.Date showDate : showDatesList)
				    {
			
				    	for(int j =0 ; j<sarr.length ; j++) 
				    	{
				    		if(sarr[j]==true )
				    		{
			con = getDBCon();
				    			updatestmt = con.prepareStatement("update tblseatsbooked set goldseatsbooked=? , silverseatsbooked=? where moviename=?");
        		
        			
				    			updatestmt.setString(1, goldSeatsStr);
				    			updatestmt.setString(2, silverSeatsStr);
				    			updatestmt.setString(3, moviename_seat);

        		
        			
				    			updatestmt.addBatch();
				    			 results = updatestmt.executeBatch();
        			
        			
				    		}
			
				    	}
				    }
       	
	
	
		}
        	catch(Exception e) {
        		e.printStackTrace();
        	}finally {
 
        		if (updatestmt != null) { 
        			updatestmt.close(); 
        		}
        		if (con != null) {
        			con.close();
        		}
        	}
		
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
		
		if(results != null) {
			try {
				HttpSession ssnuser = request.getSession(false);
			     String name =ssnuser.getAttribute("fullname");
			     long contactinfo= ssnuser.getAttribute("contact");
			     String mail = ssnuser.getAttribute("em");
			     
			     
			     LocalDate sDate = startDate.toLocalDate();
			     LocalDate eDate = endDate.toLocalDate();
			     LocalDate allDates = sDate;
	             long daysDifference = ChronoUnit.DAYS.between(sDate, eDate);
	            
	             List<java.sql.Date> showDatesList = new ArrayList<>();
	             for(int i=0 ; i<=daysDifference ; i++)
	             {
	            	showDatesList.add(java.sql.Date.valueOf(allDates));
	            	allDates = allDates.plusDays(1);
	             }
			     
	             String goldSeatsStr = (goldSeatIds != null && goldSeatIds.length > 0) 
							? String.join(",", goldSeatIds) : "";

					String silverSeatsStr = (silverSeatIds != null && silverSeatIds.length > 0) 
							? String.join(",", silverSeatIds) : "";
							
	             
			     for(java.sql.Date showDate : showDatesList)
				    {
			
				    	for(int j =0 ; j<sarr.length ; j++) 
				    	{
				    		if(sarr[j]==true )
				    		{
			     ticstmt = con.prepareStatement("insert into tblticket(moviename,unm,mob,emailid,goldseatsbooked,silverseatsbooked,dateofshow,slots,totalprice) values(?,?,?,?,?,?,?,?,?) ");
			     ticstmt.setString(1,moviename_seat);
			     ticstmt.setString(2,name);
			     ticstmt.setLong(3, contactinfo);
			     ticstmt.setString(4,mail);
			     ticstmt.setString(5,goldSeatsStr);
			     ticstmt.setString(6,silverSeatsStr);
			     ticstmt.setDate(6,showDate );
			     ticstmt.setString(9, slotval[j]);
			     ticstmt.setInt(9, totalprice);
				    		}}}
			     
			    
			     
			     
			}catch(Exception e) {
        		e.printStackTrace();
        	}finally {
 
        		if (updatestmt != null) { 
        			updatestmt.close(); 
        		}
        		if (con != null) {
        			con.close();
        		}
        	}
			
		     
		}

			
		}



		
		
		
		
			

	













//public void displaymovies() {
//Connection con =getDBCon();
//  try {
//      PreparedStatement stmt = con.prepareStatement("select * from tblmovies");
//      ResultSet rset = stmt.executeQuery();
//      
//      while(rset.next())//it read current record and record pointer moves to next record
//      {
//      	Long movieid;
//      	String moviename ;
//      	String stars;
//      	String startdate ;
//      	String enddate ;
//      	String slot912;
//      	String slot1215 ;
//      	String slot1518;
//      	String slot1821 ;
//      	Long goldprice;
//      	Long silverprice;
//      	String imagename;
//      	String language;
//      	
//      	movieid=rset.getLong("movieid");
//      	moviename=rset.getString("moviename");
//      	stars=rset.getString("stars");
//      	startdate=rset.getString("startdate");
//      	enddate=rset.getString("enddate");
//      	slot912=rset.getString("slot912");
//      	slot1215=rset.getString("slot1215");
//      	slot1518=rset.getString("slot1518");
//      	slot1821=rset.getString("slot1821");
//      	goldprice=rset.getLong("goldprice");
//      	silverprice=rset.getLong("silverprice");
//      	imagename=rset.getString("imagename");
//      	language=rset.getString("language");
//          
//
//          
//
//      }
//      con.close();
//  } catch (SQLException e) {
//      e.printStackTrace();
//  }
//}

try {
con = getDBCon();
datestmt = con.prepareStatement("select * from tblmovies where ")
}catch(SQLException e) {
e.printStackTrace();
}

SELECT *
FROM your_table
WHERE date_column BETWEEN TO_DATE('2024-01-01', 'YYYY-MM-DD') AND TO_DATE('2024-01-31', 'YYYY-MM-DD');


public boolean insertMovieWithSeats(
    int movieId, String movieName, int star, 
    java.sql.Date startDate, java.sql.Date endDate,
    boolean slot912, boolean slot1215, boolean slot1518, boolean slot1821,
    int goldPrice, int silverPrice, String imageName, String language, 
    String categoriesStr, int goldSeatsBooked, int silverSeatsBooked) {
    
    Connection con = null;
    PreparedStatement movieStmt = null;
    PreparedStatement categoryStmt = null;
    PreparedStatement seatStmt = null;
    
    try {
        con = getDBCon();
        con.setAutoCommit(false);
        
        //Insert movie
        movieStmt = con.prepareStatement(
            "INSERT INTO tblmovies VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)");
        movieStmt.setInt(1, movieId);
        movieStmt.setString(2, movieName);
        movieStmt.setInt(3, star);
        movieStmt.setDate(4, startDate);
        movieStmt.setDate(5, endDate);
        movieStmt.setString(6, String.valueOf(slot912));
        movieStmt.setString(7, String.valueOf(slot1215));
        movieStmt.setString(8, String.valueOf(slot1518));
        movieStmt.setString(9, String.valueOf(slot1821));
        movieStmt.setInt(10, goldPrice);
        movieStmt.setInt(11, silverPrice);
        movieStmt.setString(12, imageName);
        movieStmt.setString(13, language);
        
        int movieRows = movieStmt.executeUpdate();
        
        //Insert categories
        if (movieRows > 0 && categoriesStr != null && !categoriesStr.trim().isEmpty()) {
            String[] categories = categoriesStr.split(",");
            categoryStmt = con.prepareStatement(
                "INSERT INTO tblmoviecategories (movieid, category) VALUES (?, ?)");
            
            for (String category : categories) {
                category = category.trim();
                if (!category.isEmpty()) {
                    categoryStmt.setInt(1, movieId);
                    categoryStmt.setString(2, category);
                    categoryStmt.addBatch();
                }
            }
            categoryStmt.executeBatch();
        }
        
        // Insert seats for enabled slots
        if (movieRows > 0) {
            boolean[] slots = {slot912, slot1215, slot1518, slot1821};
            String[] slotNames = {"slot912", "slot1215", "slot1518", "slot1821"};
            
            seatStmt = con.prepareStatement(
                "INSERT INTO tblseatsbooked " +
                "(movieid, ttlgoldseats, ttlsilverseats, goldseatsbooked, silverseatsbooked, " +
                "dateofshow, goldavailseats, silveravailseats, slotofshow) " +
                "VALUES (?,?,?,?,?,?,?,?,?)");
            
            for (int i = 0; i < 4; i++) {
                if (slots[i]) {
                    seatStmt.setInt(1, movieId);
                    seatStmt.setInt(2, 50); // ttlgoldseats
                    seatStmt.setInt(3, 50); // ttlsilverseats
                    seatStmt.setInt(4, goldSeatsBooked);
                    seatStmt.setInt(5, silverSeatsBooked);
                    seatStmt.setDate(6, startDate);
                    seatStmt.setInt(7, 50 - goldSeatsBooked); // goldavailseats
                    seatStmt.setInt(8, 50 - silverSeatsBooked); // silveravailseats
                    seatStmt.setString(9, slotNames[i]);
                    seatStmt.addBatch();
                }
            }
            seatStmt.executeBatch();
        }
        
        con.commit();
        return true;
        
    } catch (Exception e) {
        if (con != null) {
            try { con.rollback(); } catch (Exception ignored) {}
        }
        e.printStackTrace();
        return false;
        
    } finally {
        try {
            if (seatStmt != null) seatStmt.close();
            if (categoryStmt != null) categoryStmt.close();
            if (movieStmt != null) movieStmt.close();
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        } catch (Exception ignored) {}
    }
}



public void insertIntoMovies(int movieid, String moviename , String stars, String startdate , String enddate 
		, String slot912, String slot1215 ,String slot1518,String slot1821 ,
		int goldprice,int silverprice, String imagename, String language)
{
//	LinkedList<insertMovie> list = LinkedList<insertMovie>();
	DBHandler db = new DBHandler();
	Connection con = db.getDBCon();
	PreparedStatement stmt = null ;
	
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyy");
	LocalDate desiredstartDate = LocalDate.parse(startdate,formatter);
	LocalDate desiredendDate = LocalDate.parse(enddate,formatter);
	
	String formattedStartDate = desiredstartDate.format(formatter);
	String formattedEndDate = desiredendDate.format(formatter);
	
	try{
		stmt = con.prepareStatement("insert into tblmovies values(?,?,?,?,?,?,?,?,?,?,?,?,?)");
		
		stmt.setInt(1,movieid);
		stmt.setString(2,moviename);
		stmt.setString(3,stars);
		stmt.setString(4,formattedStartDate);
		stmt.setString(5,formattedEndDate);
		stmt.setString(6,slot912);
		stmt.setString(7,slot1215);
		stmt.setString(8,slot1518);
		stmt.setString(9,slot1821);
		stmt.setInt(10,goldprice);
		stmt.setInt(11,silverprice);
		stmt.setString(12,imagename);
		stmt.setString(13,language);
		
		int rs = stmt.executeUpdate();
		
		stmt.close();
		con.close();
		
		
}
	
	catch(SQLException e){
		e.printStackTrace();
	}
	
}
if(goldcount>0 && goldSeatIds!=null ){
for (int i = 0; i < goldSeatIds.length; i++) {
	goldseatsbooked= Integer.parseInt(goldSeatIds[i]);
	sstmt.setInt(4, goldseatsbooked);
}
}
if(silvercount>0 && silverSeatIds != null ){
for (int i = 0; i < silverSeatIds.length; i++) {
	silverseatsbooked= Integer.parseInt(silverSeatIds[i]);
	sstmt.setInt(5, silverseatsbooked);
}
}

sstmt.setInt(2, ttlgoldseats);
sstmt.setInt(3, ttlsilverseats);
sstmt.setDate(6,showDate );
sstmt.setInt(7, goldavailseats);
sstmt.setInt(8, silveravailseats);
sstmt.setString(9, slotval[j]);


// j should run tb tk jb tk dates h ,,,, coz dates h toh slots h ,,, can go for 2 loops




 String name = (String) ssnuser.getAttribute("fullname");
 Long contactinfoObj = (Long) ssnuser.getAttribute("contact"); 
 String mail = (String) ssnuser.getAttribute("em");
 Integer totalpriceObj = (Integer) ssnuser.getAttribute("totalprice");
 
 
 HttpSession ssnuser = request.getSession(false);
 if (name != null && contactinfoObj !=null && mail !=null && totalpriceObj !=null ) {
        String name =(name != null)? (String) ssnuser.getAttribute("fullname") : "n/a";
     Long contactinfoObj = (contactinfoObj !=null)?(Long) ssnuser.getAttribute("contact"):0L;
     String mail =(mail !=null)? (String) ssnuser.getAttribute("em"):;
     Integer totalpriceObj = (Integer) ssnuser.getAttribute("totalprice");

     long contactinfo = (contactinfoObj != null) ? contactinfoObj.longValue() : 0L;
     int totalprice = (totalpriceObj != null) ? totalpriceObj.intValue() : 0;

    
 }
     
     HttpSession ssnuser = request.getSession(false); 
    
     String name = "n/a";
     Long contactinfoObj = 0L;
     String mail = "n/a";
     Integer totalpriceObj = 0;

  
     if (ssnuser != null) {
         Object nameObj = ssnuser.getAttribute("fullname");
         name = (nameObj != null) ? (String) nameObj : "n/a";

         Object contactObj = ssnuser.getAttribute("contact");
         contactinfoObj = (contactObj != null) ? (Long) contactObj : 0L;

         Object mailObj = ssnuser.getAttribute("em");
         mail = (mailObj != null) ? (String) mailObj : "n/a";

         Object priceObj = ssnuser.getAttribute("totalprice");
         totalpriceObj = (priceObj != null) ? (Integer) priceObj : 0;
     }

     long contactinfo = contactinfoObj;
     int totalprice = totalpriceObj;


//for updation of tblseatsbooked

if(movieRows>0) {
	String moviename_seat=moviename;
       
 
    try {
    	updateTblSeats(moviename_seat, null, null);
    } catch (Exception e) {
        e.printStackTrace();
    }
}

//for ticket 
//String moviename , String username, long contact ,String emailid , int goldseatsbooked 
//, int silverseatsbooked ,java.sql.Date startDate,java.sql.Date endDate ,  Boolean sarr[] ,String slotval[] , Long goldprice, Long silverprice 

  if (movieRows > 0 ) {
   
	long gp = goldprice;
	long sp = silverprice;
	long totalprice = gp+
	ticstmt = con.prepareStatement(
        "INSERT INTO tblticket (totalprice) VALUES (?)");
    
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

//update

	if(ticresults != null) {
		try {
        	updateTblSeats(moviename_seat, goldSeatsStr, silverSeatsStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
 try {
response.sendRedirect
updateTblSeats(moviename_seat, goldSeatsStr, silverSeatsStr);
} catch (Exception e) {
e.printStackTrace();
}

}

 finally {

if (categoryStmt != null) { try { categoryStmt.close(); } catch (SQLException e) { e.printStackTrace(); } }
if (stmt != null) { try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); } }
if (con != null) { try { con.close(); } catch (SQLException e) { e.printStackTrace(); } }
}


	con = getDBCon() ;
	PreparedStatement ticstmt = null;
 //make cookie
int ticin=0;
boolean booking =(goldSeatIds!=null || silverSeatIds!=null);
    Cookie gold = new Cookie("goldSeatsStr",goldSeatsStr);
Cookie silver = new Cookie("silverSeatsStr",silverSeatsStr);
  ssnuser.setAttribute("showDatesList", showDatesList);
ssnuser.setAttribute("slotval", slotval);

shows = sstmt.executeUpdate();



 if(booking) {
		//for ticket 
	    //String moviename , String username, long contact ,String emailid , int goldseatsbooked 
	    //, int silverseatsbooked ,java.sql.Date startDate,java.sql.Date endDate ,  Boolean sarr[] ,String slotval[] , Long goldprice, Long silverprice 
		
		
	     String name =(String)ssnuser.getAttribute("fullname");
	     long contactinfo= (Long)ssnuser.getAttribute("contact");
	     String mail =(String) ssnuser.getAttribute("em");
	    int totalprice = (int) ssnuser.getAttribute("totalprice");
	    
		ticstmt = con.prepareStatement("insert into tblticket(moviename,unm,mob,emailid,goldseatsbooked,silverseatsbooked,dateofshow,slots,totalprice) values(?,?,?,?,?,?,?,?,?)");
		 ticstmt.setString(1,moviename_seat);
	     ticstmt.setString(2,name);
	     ticstmt.setLong(3, contactinfo);
	     ticstmt.setString(4,mail);
	     ticstmt.setString(5,goldSeatsStr);
	     ticstmt.setString(6,silverSeatsStr);
	     ticstmt.setDate(7,showDate );
	     ticstmt.setString(8, slotval[j]);
	     ticstmt.setInt(9, totalprice);
	     
	     ticstmt.addBatch();
		 ticin = ticstmt.executeUpdate();
		
	}
if (seatin != null && ticin >0 ) {
	 response.sendRedirect(request.getContextPath()+"/seats?showDate="+showDate+"+&slotval=+"+slotval[j]+"");
	 */