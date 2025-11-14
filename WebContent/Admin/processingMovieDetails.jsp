<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
<%@page import="java.time.LocalDate" %> 
<%@page import="java.time.format.DateTimeFormatter" %> 
<%@page import="bookmyshow.DBHandler" %>
<%@page import="java.util.List" %>
<%@page import="bookmyshow.insertMovie" %>
<%@page import="java.sql.Connection" %>
<%@page import="java.sql.PreparedStatement" %>
<%@page import="java.sql.SQLException" %>
<%@page import="java.sql.ResultSet" %>
<%@page import="java.sql.Date" %>
<%@page import="java.time.format.DateTimeParseException" %>
<%@page import="java.text.SimpleDateFormat" %>
<%@page import="java.time.temporal.ChronoUnit" %>

    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>


<%
    
    String moviename = request.getParameter("moviename");
    String star = request.getParameter("star");
    String startdate = request.getParameter("startdate");
    String enddate = request.getParameter("enddate");
    
   /*  String slot912 = request.getParameter("slot912");
    String slot1215 = request.getParameter("slot1215");
    String slot1518 = request.getParameter("slot1518");
    String slot1821 = request.getParameter("slot1821"); */
    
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
    
   
    String gpStr = request.getParameter("gp");
    String spStr = request.getParameter("sp");

    String imagename = request.getParameter("imagename");
    String language = request.getParameter("language");
    
    
    String categoriesStr = request.getParameter("categories"); 
    
    try {
       
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate formattedStartDate = LocalDate.parse(startdate, formatter);
        LocalDate formattedEndDate = LocalDate.parse(enddate, formatter);

        java.sql.Date startDate = java.sql.Date.valueOf(formattedStartDate);
        java.sql.Date endDate = java.sql.Date.valueOf(formattedEndDate);

      
        Long goldprice = (gpStr != null && !gpStr.isEmpty()) ? Long.parseLong(gpStr) : 0L;
        Long silverprice = (spStr != null && !spStr.isEmpty()) ? Long.parseLong(spStr) : 0L;

        
        DBHandler db = new DBHandler();
        db.insertTblmovies(moviename, star, startDate, endDate,
        		slot912_db, slot1215_db, slot1518_db, slot1821_db,
            goldprice, silverprice, imagename, language, categoriesStr);
		
       
        response.sendRedirect(request.getContextPath() + "/Admin/adminhomepage.jsp");

    } catch (DateTimeParseException e) {
      
        out.println("<h3>Error: Invalid Date Format. Please use yyyy-MM-dd.</h3>");
        e.printStackTrace();
    } catch (NumberFormatException e) {
    
        out.println("<h3>Error: Invalid Gold or Silver Price format.</h3>");
        e.printStackTrace();
    } catch (Exception e) {
        
        out.println("<h3>An error occurred during movie insertion.</h3>");
        e.printStackTrace();
    }
%>






<%--
//seats work
	String moviename_seat = request.getParameter("moviename");

	String startdate_seat = request.getParameter("startdate");
	String enddate_seat = request.getParameter("enddate");
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	java.sql.Date startDate = new java.sql.Date(sdf.parse(startdate).getTime());
	java.sql.Date endDate = new java.sql.Date(sdf.parse(enddate).getTime());
	
	
 	Boolean sarr[] = {slot912,slot1215,slot1518,slot1821};
 	String slotval[] = {"slot912","slot1215","slot1518","slot1821"};
 	
 	String[] goldSeatIds = request.getParameterValues("goldseats");
    String[] silverSeatIds = request.getParameterValues("silverseats");
    
   	
	
 	DBHandler db = new DBHandler();
 	db.insertSeatbooked(moviename_seat, goldSeatIds , silverSeatIds , startDate,
 			 endDate,  sarr, slotval );
--%>


<%--
//seats booked
					
		String[] goldSeatIds = request.getParameterValues("goldseats");
    String[] silverSeatIds = request.getParameterValues("silverseats");
    
    int goldcount = (goldSeatIds != null ) ? goldSeatIds.length:0;
    int silvercount = (silverSeatIds != null ) ? silverSeatIds.length:0;
    
    int goldseatsbooked=0;
	int silverseatsbooked=0;
	
	if(goldcount>0 && goldSeatIds!=null ){
	    	for (int i = 0; i < goldSeatIds.length; i++) {
	    		goldseatsbooked= Integer.parseInt(goldSeatIds[i]);
	           
	        }
	    }
	
	 if(silvercount>0 && silverSeatIds != null ){
	    	for (int i = 0; i < silverSeatIds.length; i++) {
	    		silverseatsbooked= Integer.parseInt(silverSeatIds[i]);
	           
	        }
	    }
	 
	 int goldavailseats = 50 - goldcount;
  	int silveravailseats = 50 - silvercount;
		            
		            
		           
		            
				
					
					 
	         	
	         	
--%>














<!--public void insertTblmovies(Long movieid, String moviename, String star, 
			    java.sql.Date startDate, java.sql.Date endDate,
			    String slot912, String slot1215, String slot1518, String slot1821,
			    Long goldprice, Long silverPrice, String imageName, String language)   -->
	<%--
	
 	String moviename = request.getParameter("moviename");
 	String star = request.getParameter("star") ;
 	String startdate = request.getParameter("startdate") ;
 	String enddate =  request.getParameter("enddate") ;

 	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    LocalDate formattedStartDate = LocalDate.parse(startdate, formatter);
    LocalDate formattedEndDate = LocalDate.parse(enddate, formatter);

    java.sql.Date startDate = java.sql.Date.valueOf(formattedStartDate);
    java.sql.Date endDate = java.sql.Date.valueOf(formattedEndDate);
	
    String slot912= request.getParameter("slot912") ;
	String slot1215 = request.getParameter("slot1215")  ;
	String slot1518 = request.getParameter("slot1518");
	String slot1821 = request.getParameter("slot1821");
	Long goldprice = Long.parseLong(request.getParameter("gp"));
	Long silverprice = Long.parseLong(request.getParameter("sp"));
	String imagename = request.getParameter("imagename");
	String language = request.getParameter("language");
	
	String categoriesStr = request.getParameter("categories");
	try{
		DBHandler db = new DBHandler();
		db.insertTblmovies(  moviename,  star, 
			    startDate, endDate,
			     slot912,  slot1215,  slot1518,  slot1821,
			     goldprice,  silverprice,  imagename,  language,categoriesStr);
	}
	catch(Exception e){
		e.printStackTrace();
	}
	
	--%>

<!-- int movieId, String movieName, int star, 
		    java.sql.Date startDate, java.sql.Date endDate,
		    boolean slot912, boolean slot1215, boolean slot1518, boolean slot1821,
		    int goldPrice, int silverPrice, String imageName, String language, 
		    String categoriesStr, int goldSeatsBooked, int silverSeatsBooked -->
	 <%--
	 String message = "Successfully updated";
	 Connection con=null;
	 PreparedStatement stmt = null ;
	 try 
	    {
	 	Long movieid = Long.parseLong(request.getParameter("movieid"));
	 	String moviename = request.getParameter("moviename");
	 	String stars = request.getParameter("star") ;
	 	String startdate = request.getParameter("startdate") ;
	 	String enddate =  request.getParameter("enddate") ;

	 	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate formattedStartDate = LocalDate.parse(startdate, formatter);
        LocalDate formattedEndDate = LocalDate.parse(enddate, formatter);

        java.sql.Date sqlStartDate = java.sql.Date.valueOf(formattedStartDate);
        java.sql.Date sqlEndDate = java.sql.Date.valueOf(formattedEndDate);
		
        
        
        String slot912= request.getParameter("slot912") ;
		String slot1215 = request.getParameter("slot1215")  ;
		String slot1518 = request.getParameter("slot1518");
		String slot1821 = request.getParameter("slot1821");
		Long goldprice = Long.parseLong(request.getParameter("goldprice"));
		Long silverprice = Long.parseLong(request.getParameter("silverprice"));
		String imagename = request.getParameter("imagename");
		String language = request.getParameter("lang");

		DBHandler db = new DBHandler();
		con = db.getDBCon();
			
			
				stmt = con.prepareStatement("INSERT INTO tblmovies VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)");
				
				stmt.setLong(1,movieid);
				stmt.setString(2,moviename);
				stmt.setString(3,stars);
				stmt.setDate(4,sqlStartDate);
				stmt.setDate(5,sqlEndDate);
				stmt.setString(6,slot912);
				stmt.setString(7,slot1215);
				stmt.setString(8,slot1518);
				stmt.setString(9,slot1821);
				stmt.setLong(10,goldprice);
				stmt.setLong(11,silverprice);
				stmt.setString(12,imagename);
				stmt.setString(13,language);
				
				 stmt.executeUpdate();	
				 out.println("Added Successfully");
		}
			
			catch(Exception e){
				 message = "Error occurred: " + e.getMessage();
				    e.printStackTrace();
			}
			 finally {
				    if (stmt != null) try { stmt.close(); } catch (SQLException e) { }
				    if (con != null) try { con.close(); } catch (SQLException e) { }
				}	
	
	 response.sendRedirect(request.getContextPath()+"/Admin/adminhomepage.jsp");
    
	--%>
	
	
	
	
	
	
	<%--
	
	
			/* DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			LocalDate desiredstartDate = LocalDate.parse(startdate,formatter);
			LocalDate desiredendDate = LocalDate.parse(enddate,formatter); */
			/* 
			String formattedStartDate = desiredstartDate.format(formatter);
			String formattedEndDate = desiredendDate.format(formatter); */
			
			
	 Long movieid = Long.parseLong(request.getParameter("movieid"));
	String moviename = request.getParameter("moviename");
	String stars = request.getParameter("stars") ;
	String startdate = request.getParameter("startdate") ;
	String enddate =  request.getParameter("enddate") ;
	
/* 	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	LocalDate desiredstartDate = LocalDate.parse(startdate,formatter);
	LocalDate desiredendDate = LocalDate.parse(enddate,formatter); */
	
	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    try 
    {
        // Parse strings to java.time.LocalDate
        LocalDate formattedStartDate = LocalDate.parse(startdate, formatter);
        LocalDate formattedEndDate = LocalDate.parse(enddate, formatter);

        // Convert java.time.LocalDate to java.sql.Date (if necessary for a legacy database)
        java.sql.Date sqlStartDate = java.sql.Date.valueOf(formattedStartDate);
        java.sql.Date sqlEndDate = java.sql.Date.valueOf(formattedEndDate);

	
	String slot912= request.getParameter("slot912") ;
	String slot1215 = request.getParameter("slot1215")  ;
	String slot1518 = request.getParameter("slot1518");
	String slot1821 = request.getParameter("slot1821");
	Long goldprice = Long.parseLong(request.getParameter("goldprice"));
	Long silverprice = Long.parseLong(request.getParameter("silverprice"));
	String imagename = request.getParameter("imagename");
	String language = request.getParameter("lang");
	
	/* public void insertIntoMovies(int movieid, String moviename , String stars, String startdate , String enddate 
				, String slot912, String slot1215 ,String slot1518,String slot1821 ,
				int goldprice,int silverprice, String imagename, String language)
		{ */
		
		

			DBHandler db = new DBHandler();
			Connection con = db.getDBCon();
			PreparedStatement stmt = null ;
			
			/* DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			LocalDate desiredstartDate = LocalDate.parse(startdate,formatter);
			LocalDate desiredendDate = LocalDate.parse(enddate,formatter); */
			/* 
			String formattedStartDate = desiredstartDate.format(formatter);
			String formattedEndDate = desiredendDate.format(formatter); */
			
			try{
				stmt = con.prepareStatement("insert into tblmovies values(?,?,?,?,?,?,?,?,?,?,?,?,?)");
				
				stmt.setLong(1,movieid);
				stmt.setString(2,moviename);
				stmt.setString(3,stars);
				stmt.setString(4,formattedStartDate.toString());
				stmt.setString(5,formattedEndDate.toString());
				stmt.setString(6,slot912);
				stmt.setString(7,slot1215);
				stmt.setString(8,slot1518);
				stmt.setString(9,slot1821);
				stmt.setLong(10,goldprice);
				stmt.setLong(11,silverprice);
				stmt.setString(12,imagename);
				stmt.setString(13,language);
				
				 stmt.executeUpdate();
				
				/* stmt.close();
				con.close(); */
				
				
		}
			
			catch(SQLException e){
				e.printStackTrace();
			}
			finally {
				  
			    if (stmt != null) {
			        try {
			            stmt.close();
			        } catch (SQLException e) { 
			          
			        	System.out.println("Error closing PreparedStatement: " + e.getMessage());
			        }
			    }
			    if (con != null) {
			        try {
			            con.close();
			        } catch (SQLException e) {
			           
			            System.out.println("Error closing Connection: " + e.getMessage());
			        }
			    }
			}

			
		//}
	--%>
	
		<%--
		
		try{
		 int movieid = Integer.parseInt(request.getParameter("movieid"));
			String moviename = request.getParameter("moviename");
			String stars = request.getParameter("stars") ;
			String startdate = request.getParameter("startdate") ;
			String enddate =  request.getParameter("enddate") ;
			
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			LocalDate desiredstartDate = LocalDate.parse(startdate,formatter);
			LocalDate desiredendDate = LocalDate.parse(enddate,formatter);
			
			String slot912= request.getParameter("slot912") ;
			String slot1215 = request.getParameter("slot1215")  ;
			String slot1518 = request.getParameter("slot1518");
			String slot1821 = request.getParameter("slot1821");
			int goldprice = Integer.parseInt(request.getParameter("goldprice"));
			int silverprice = Integer.parseInt(request.getParameter("silverprice"));
			String imagename = request.getParameter("imagename");
			String language = request.getParameter("lang");
			
		insertIntoMovies(movieid,  moviename , stars, desiredstartDate ,desiredendDate 
					, slot912,  slot1215 , slot1518, slot1821 ,
					 goldprice, silverprice, imagename,  language); 
			
					 /* insertIntoMovies(int , String  , String , String  , String  
			, String , String  ,String ,String  ,
			int ,int , String , String ); */			 
					 
		}
			catch(Exception e){
				e.printStackTrace();
		}
	
	
	--%>
	
</body>
</html>