package bookmyshow;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/movies_insert")
public class movies_insert extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Declare resources outside of try-with-resources to use for rollback/close in older Java versions
        Connection con = null;
        PreparedStatement stmt = null;
        PreparedStatement categoryStmt = null;
        
        java.sql.Date startDate = null; // Changed from Date dateofshow=null;

        try {
            // --- 1. VALIDATION AND PARSING ---
            
            // Validate and parse moviename
            String moviename = request.getParameter("moviename");
            if (moviename == null || moviename.trim().isEmpty()) {
                throw new IllegalArgumentException("Movie Name is required.");
            }
            moviename = moviename.trim();
            
            // Validate and parse star rating
            String starStr = request.getParameter("star");
            if (starStr == null || starStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Star rating is required.");
            }
            // Parse here to trigger NumberFormatException if input is non-numeric
            
            
            // Validate and parse dates
            String startdateStr = request.getParameter("startdate");
            String enddateStr = request.getParameter("enddate");
            if (startdateStr == null || startdateStr.trim().isEmpty() || enddateStr == null || enddateStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Start and End dates are required.");
            }
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            // Parsing the date string might throw ParseException, which is caught by the main catch block
            startDate = new java.sql.Date(sdf.parse(startdateStr).getTime());
            java.sql.Date endDate = new java.sql.Date(sdf.parse(enddateStr).getTime());

            // Parse slot parameters (Boolean parsing is safe)
            String slot912_db = String.valueOf(Boolean.parseBoolean(request.getParameter("slot912")));
            String slot1215_db = String.valueOf(Boolean.parseBoolean(request.getParameter("slot1215")));
            String slot1518_db = String.valueOf(Boolean.parseBoolean(request.getParameter("slot1518")));
            String slot1821_db = String.valueOf(Boolean.parseBoolean(request.getParameter("slot1821")));
            
            boolean slot912 = Boolean.parseBoolean(request.getParameter("slot912")); // Used for redirect URL
            boolean slot1215 = Boolean.parseBoolean(request.getParameter("slot1215")); // Used for redirect URL
            boolean slot1518 = Boolean.parseBoolean(request.getParameter("slot1518")); // Used for redirect URL
            boolean slot1821 = Boolean.parseBoolean(request.getParameter("slot1821")); // Used for redirect URL

            // Validate and parse prices
            int goldprice = Integer.parseInt(request.getParameter("gp")); // Triggers NumberFormatException
            int silverprice = Integer.parseInt(request.getParameter("sp")); // Triggers NumberFormatException
            
            // Validate imagename
            String imagename = request.getParameter("imagename");
            if (imagename == null || imagename.trim().isEmpty()) {
                throw new IllegalArgumentException("Image name is required.");
            }
            imagename = imagename.trim();
            
            // Validate language
            String language = request.getParameter("language");
            if (language == null || language.trim().isEmpty()) {
                throw new IllegalArgumentException("Language is required.");
            }
            language = language.trim();

            // Parse categories
            String categoriesStr = request.getParameter("categories");
            List<String> categories = null;
            if (categoriesStr != null && !categoriesStr.trim().isEmpty()) {
                categories = Arrays.stream(categoriesStr.split(","))
                        .map(String::trim)
                        .filter(c -> !c.isEmpty())
                        .collect(Collectors.toList());
            }

            // --- 2. DATABASE TRANSACTION ---
            
            DBHandler db = new DBHandler();
            con = db.getDBCon();
            // Start transaction
            con.setAutoCommit(false); 

            // Insert into tblmovies (Do NOT include movieid, the trigger handles it)
            String movieSQL = "INSERT INTO tblmovies("
                    + "moviename, stars, startdate, enddate, slot912, slot1215, slot1518, slot1821, goldprice, silverprice, imagename, language"
                    + ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
                    
            stmt = con.prepareStatement(movieSQL);
            stmt.setString(1, moviename);
            stmt.setString(2, starStr); // Changed from setString to setInt
            stmt.setDate(3, startDate);
            stmt.setDate(4, endDate);
            stmt.setString(5, slot912_db);
            stmt.setString(6, slot1215_db);
            stmt.setString(7, slot1518_db);
            stmt.setString(8, slot1821_db);
            stmt.setInt(9, goldprice);
            stmt.setInt(10, silverprice);
            stmt.setString(11, imagename);
            stmt.setString(12, language);

            int movieRows = stmt.executeUpdate();
            
            // Insert categories
            if (movieRows > 0 && categories != null && !categories.isEmpty()) {
                categoryStmt = con.prepareStatement("INSERT INTO tblmoviecategories (moviename, category) VALUES (?, ?)");
                for (String category : categories) {
                    categoryStmt.setString(1, moviename);
                    categoryStmt.setString(2, category);
                    categoryStmt.addBatch();
                }
                categoryStmt.executeBatch();
            }
            
            // ⭐ CRITICAL FIX: Commit transaction to save changes permanently
            con.commit(); 
            
            // --- 3. REDIRECTION ---
            
            if (movieRows > 0) {
                // Success: Redirect to movie selection page
                response.sendRedirect(request.getContextPath() 
                    + "/User/movieselectpage.jsp?dateofshow=" + startDate
                    + "&slot912=" + slot912
                    + "&slot1215=" + slot1215
                    + "&slot1518=" + slot1518
                    + "&slot1821=" + slot1821);
            } else {
                // Failure: Redirect to error page
                response.sendRedirect(request.getContextPath() + "/Admin/err_movieinsert.jsp");
            }

        } catch (Exception e) {
            // Catches ParseException, NumberFormatException, IllegalArgumentException, and SQLException
            
            // Rollback the transaction on any error
            if (con != null) {
                try { 
                    con.rollback(); 
                } catch (Exception ignored) {}
            }
            
            e.printStackTrace(); // Log the error on the server console
            
            String errorMsg = e.getMessage();
            
            // Provide a better error message for common input issues
            if (e instanceof NumberFormatException) {
                 errorMsg = "Invalid number format. Please check all numeric fields (Star rating, Gold/Silver prices).";
            } else if (e.getMessage() != null && e.getMessage().contains("ORA-00001")) {
                 errorMsg = "Data integrity error: The Movie Name or Image Name you entered already exists.";
            } else if (e.getMessage() != null && e.getMessage().contains("ORA-04098")) {
                 // The database trigger is still invalid. This requires a manual fix in the SQL client.
                 errorMsg = "Database Error (ORA-04098): The movie ID trigger is invalid. Please contact the administrator.";
            }
            
            // Redirect to the error page with the encoded message
            String errorUrl = request.getContextPath() + "/Admin/err_movieinsert.jsp"
                    + "?errormsg=" + URLEncoder.encode(errorMsg, "UTF-8");
            response.sendRedirect(errorUrl);

        } finally {
            // Close resources
            try {
                if (categoryStmt != null) categoryStmt.close();
                if (stmt != null) stmt.close();
                if (con != null) {
                    con.setAutoCommit(true); // Reset to default
                    con.close();
                }
            } catch (Exception ignored) {}
        }
    }
}



/*package bookmyshow;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/movies_insert")
public class movies_insert extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Connection con = null;
        PreparedStatement stmt = null;
        PreparedStatement categoryStmt = null;
        PreparedStatement sstmt = null;
        Date dateofshow = null;
        
        try {
            // Validate and parse movieid
            String movieidStr = request.getParameter("movieid");
            if (movieidStr == null || movieidStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Movie ID is required");
            }
            int movieid = Integer.parseInt(movieidStr.trim());
            
            // Validate and parse moviename
            String moviename = request.getParameter("moviename");
            if (moviename == null || moviename.trim().isEmpty()) {
                throw new IllegalArgumentException("Movie Name is required");
            }
            moviename = moviename.trim();
            
            // Validate and parse star rating
            String starStr = request.getParameter("star");
            if (starStr == null || starStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Star rating is required");
            }
            int star = Integer.parseInt(starStr.trim());

            // Validate and parse dates
            String startdate = request.getParameter("startdate");
            String enddate = request.getParameter("enddate");
            if (startdate == null || startdate.trim().isEmpty()) {
                throw new IllegalArgumentException("Start date is required");
            }
            if (enddate == null || enddate.trim().isEmpty()) {
                throw new IllegalArgumentException("End date is required");
            }
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.sql.Date startDate = new java.sql.Date(sdf.parse(startdate).getTime());
            java.sql.Date endDate = new java.sql.Date(sdf.parse(enddate).getTime());
            dateofshow = startDate;
            
            // Parse slot parameters with defaults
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
            
            // Validate and parse prices
            String gpStr = request.getParameter("gp");
            if (gpStr == null || gpStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Gold price is required");
            }
            int gp = Integer.parseInt(gpStr.trim());
            
            String spStr = request.getParameter("sp");
            if (spStr == null || spStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Silver price is required");
            }
            int sp = Integer.parseInt(spStr.trim());
            
            // Validate imagename
            String imagename = request.getParameter("imagename");
            if (imagename == null || imagename.trim().isEmpty()) {
                throw new IllegalArgumentException("Image name is required");
            }
            imagename = imagename.trim();
            
            // Validate language
            String language = request.getParameter("language");
            if (language == null || language.trim().isEmpty()) {
                throw new IllegalArgumentException("Language is required");
            }
            language = language.trim();

            // Parse categories
            String categoriesStr = request.getParameter("categories");
            List<String> categories = null;
            if (categoriesStr != null && !categoriesStr.trim().isEmpty()) {
                categories = Arrays.stream(categoriesStr.split(","))
                        .map(String::trim)
                        .filter(c -> !c.isEmpty())
                        .collect(Collectors.toList());
            }
 
            // Database connection
            DBHandler db = new DBHandler();
            con = db.getDBCon();
            con.setAutoCommit(false);

            // Insert into tblmovies
            stmt = con.prepareStatement("INSERT INTO tblmovies VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)");
            stmt.setInt(1, movieid);
            stmt.setString(2, moviename);
            stmt.setInt(3, star);
            stmt.setDate(4, startDate);
            stmt.setDate(5, endDate);
            stmt.setString(6, slot912_db);
            stmt.setString(7, slot1215_db);
            stmt.setString(8, slot1518_db);
            stmt.setString(9, slot1821_db);
            stmt.setInt(10, gp);
            stmt.setInt(11, sp);
            stmt.setString(12, imagename);
            stmt.setString(13, language);

            int movieRows = stmt.executeUpdate();
            
            // Insert categories
            if (movieRows > 0 && categories != null && !categories.isEmpty()) {
                categoryStmt = con.prepareStatement("INSERT INTO tblmoviecategories (movieid, category) VALUES (?, ?)");
                for (String category : categories) {
                    categoryStmt.setInt(1, movieid);
                    categoryStmt.setString(2, category);
                    categoryStmt.addBatch();
                }
                categoryStmt.executeBatch();
            }
            
            // Commit transaction
            con.commit();
            
            // Redirect based on success
            if (movieRows > 0) {
                response.sendRedirect(request.getContextPath() + 
                    "/User/movieselectpage.jsp?dateofshow=" + startDate + 
                    "&slot912=" + slot912 + 
                    "&slot1215=" + slot1215 + 
                    "&slot1518=" + slot1518 + 
                    "&slot1821=" + slot1821);
            } else {
                response.sendRedirect(request.getContextPath() + "/Admin/err_movieinsert.jsp");
            }

        } catch (NumberFormatException e) {
            e.printStackTrace();
            System.err.println("NumberFormatException - Invalid number format in form data");
            
            if (con != null) {
                try { 
                    con.rollback(); 
                } catch (Exception ignored) {}
            }
            
            String errorMsg = "Invalid number format. Please check all numeric fields (Movie ID, Rating, Prices).";
            String errorUrl = request.getContextPath() + "/Admin/err_movieinsert.jsp" +
                    "?errormsg=" + URLEncoder.encode(errorMsg, "UTF-8");
            response.sendRedirect(errorUrl);
            
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            System.err.println("IllegalArgumentException - " + e.getMessage());
            
            if (con != null) {
                try { 
                    con.rollback(); 
                } catch (Exception ignored) {}
            }
            
            String errorUrl = request.getContextPath() + "/Admin/err_movieinsert.jsp" +
                    "?errormsg=" + URLEncoder.encode(e.getMessage(), "UTF-8");
            response.sendRedirect(errorUrl);
            
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Exception - " + e.getMessage());
            
            if (con != null) {
                try { 
                    con.rollback(); 
                } catch (Exception ignored) {}
            }
            
            String errorUrl = request.getContextPath() + "/Admin/err_movieinsert.jsp" +
                    "?errormsg=" + URLEncoder.encode(e.getMessage(), "UTF-8");
            response.sendRedirect(errorUrl);

        } finally {
            try {
                if (sstmt != null) sstmt.close();
                if (categoryStmt != null) categoryStmt.close();
                if (stmt != null) stmt.close();
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception ignored) {}
        }
    }
}*/

/*
package bookmyshow;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/movies_insert")
public class movies_insert extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Connection con = null;
        PreparedStatement stmt = null;
        PreparedStatement categoryStmt = null;
        Date dateofshow=null;
        try {
            
           // int movieid = Integer.parseInt(request.getParameter("movieid"));
            String moviename = request.getParameter("moviename");
            String star = request.getParameter("star");

            String startdate = request.getParameter("startdate");
            String enddate = request.getParameter("enddate");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.sql.Date startDate = new java.sql.Date(sdf.parse(startdate).getTime());
            java.sql.Date endDate = new java.sql.Date(sdf.parse(enddate).getTime());
            dateofshow=startDate;
                     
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
            
            int goldprice = Integer.parseInt(request.getParameter("gp"));
            int silverprice = Integer.parseInt(request.getParameter("sp"));
            String imagename = request.getParameter("imagename");
            String language = request.getParameter("language");

           
            String categoriesStr = request.getParameter("categories");
            List<String> categories = null;
            if (categoriesStr != null && !categoriesStr.trim().isEmpty()) {
                categories = Arrays.stream(categoriesStr.split(","))
                        .map(String::trim)
                        .filter(c -> !c.isEmpty())
                        .collect(Collectors.toList());
            }
 
            
            DBHandler db = new DBHandler();
            con = db.getDBCon();
            con.setAutoCommit(false);

            
            stmt = con.prepareStatement("INSERT INTO tblmovies(moviename,stars,startdate,enddate,slot912,slot1215,slot1518,slot1821,goldprice,silverprice,imagename,language) VALUES(?,?,?,?,?,?,?,?,?,?,?,?)");
            stmt.setString(1,moviename);
			stmt.setString(2,star);
			stmt.setDate(3,startDate);
			stmt.setDate(4,endDate);
			stmt.setString(5,slot912_db);
			stmt.setString(6,slot1215_db);
			stmt.setString(7,slot1518_db);
			stmt.setString(8,slot1821_db);
			stmt.setInt(9,goldprice);
			stmt.setInt(10,silverprice);
			stmt.setString(11,imagename);
			stmt.setString(12,language);

            int movieRows = stmt.executeUpdate();
            
           
          //  int seats = 0;
            if (movieRows > 0 && categories != null && !categories.isEmpty()) {
                categoryStmt = con.prepareStatement("INSERT INTO tblmoviecategories (moviename, category) VALUES (?, ?)");
                for (String category : categories) {
                    categoryStmt.setString(1, moviename);
                    categoryStmt.setString(2, category);
                    categoryStmt.addBatch();
                }
                categoryStmt.executeBatch();
            }
            
        
            
            
            String[] goldSeatIds = request.getParameterValues("goldseats");
            String[] silverSeatIds = request.getParameterValues("silverseats");
          
            int goldcount = (goldSeatIds != null ) ? goldSeatIds.length:0;
            int silvercount = (silverSeatIds != null ) ? silverSeatIds.length:0;
            int gs = 0;
            int ss=0;
            if(movieRows>0) {
            	
            	int ttlgoldseats=50;
            	int ttlsilverseats=50;
            	
            	 if(goldcount>0 && goldSeatIds!=null ){
            	    	for (int i = 0; i < goldSeatIds.length; i++) {
            	            gs= Integer.parseInt(goldSeatIds[i]);
            	           
            	        }
            	    }
            	
            	 if(silvercount>0 && silverSeatIds != null ){
            	    	for (int i = 0; i < silverSeatIds.length; i++) {
            	            ss= Integer.parseInt(silverSeatIds[i]);
            	           
            	        }
            	    }
            	
            	int goldavailseats=50-goldcount;
            	int silveravailseats=50 - silvercount;
        
            Boolean sarr[] = {slot912,slot1215,slot1518,slot1821};
            String slotval[] = {"slot912","slot1215","slot1518","slot1821"};
            
            	for(int j =0 ; j<4 ; j++) {
            		if(sarr[j]==true ) {
            		PreparedStatement	sstmt = con.prepareStatement("insert into tblseatsbooked(movieid,ttlgoldseats,ttlsilverseats,goldseatsbooked,silverseatsbooked,dateofshow,goldavailseats,silveravailseats,slotofshow) values(?,?,?,?,?,?,?,?,?)");
            			
            			sstmt.setInt(1, movieid);
            			sstmt.setInt(2, ttlgoldseats);
            			sstmt.setInt(3, ttlsilverseats);
            			sstmt.setInt(4, gs);
            			sstmt.setInt(5, ss);
            			sstmt.setDate(6,startDate );
            			sstmt.setInt(7, goldavailseats);
            			sstmt.setInt(8, silveravailseats);
            			sstmt.setString(9, slotval[j]);
            			
            			seats = sstmt.executeUpdate();
            		}
           	
            		}}&& seats>0
              
            	
            
            
            
           
            con.commit();
            
            if (movieRows > 0 ) {
                response.sendRedirect(request.getContextPath() + "/User/movieselectpage.jsp?dateofshow="+startDate+"&slot912="+slot912+"&slot1215="+slot1215+"&slot1518="+slot1518+"&slot1821="+slot1821+"");
            } else {
                response.sendRedirect(request.getContextPath() + "/Admin/err_movieinsert.jsp");
            }

        } catch (Exception e) {
           
            if (con != null) try { con.rollback(); } catch (Exception ignored) {}
            String errorUrl = request.getContextPath() + "/Admin/err_movieinsert.jsp"
                    + "?errormsg=" + URLEncoder.encode(e.getMessage(), "UTF-8");
            response.sendRedirect(errorUrl);

        } finally {
            // Close resources
            try {
                if (categoryStmt != null) categoryStmt.close();
                if (stmt != null) stmt.close();
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception ignored) {}
        }
    }
}

*/
/*	if(sarr[j]==false && i==1) {
PreparedStatement	estmt = con.prepareStatement("insert into tblseatsbooked(movieid,ttlgoldseats,ttlsilverseats,goldseatsbooked,silverseatsbooked,dateofshow,goldavailseats,silveravailseats,slotofshow) values(?,?,?,?,?,?,?,?,?)");
//estmt.setInt(1,idseat);
estmt.setInt(1, movieId);
estmt.setInt(2, ttlgoldseats);
estmt.setInt(3, ttlsilverseats);
estmt.setInt(4, goldseatsbooked);
estmt.setInt(5, silverseatsbooked);
estmt.setDate(6,endDate );
estmt.setInt(7, goldavailseats);
estmt.setInt(8, silveravailseats);
estmt.setString(9, slotval[j]);

seats = estmt.executeUpdate();
}*/

/*DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
LocalDate startDate = LocalDate.parse(startdate,formatter);
LocalDate endDate = LocalDate.parse(enddate,formatter);
Period difference = Period.between(startDate, endDate);
System.out.println(difference);*/

//String datearr[] = new String[]

/* String slot912 = String.valueOf(Boolean.parseBoolean(request.getParameter("slot912")));
String slot1215 = String.valueOf(Boolean.parseBoolean(request.getParameter("slot1215")));
String slot1518 = String.valueOf(Boolean.parseBoolean(request.getParameter("slot1518")));
String slot1821 = String.valueOf(Boolean.parseBoolean(request.getParameter("slot1821")));

String slot912 = request.getParameter("slot912");
String slot1215 = request.getParameter("slot1215");
String slot1518 = request.getParameter("slot1518");
String slot1821 = request.getParameter("slot1821");*/

/*	for(int j =0 ; j<4 ; j++) {
if(sarr[j]==true ) {
PreparedStatement	sstmt = con.prepareStatement("insert into tblseatsbooked(movieid,ttlgoldseats,ttlsilverseats,goldseatsbooked,silverseatsbooked,dateofshow,goldavailseats,silveravailseats,slotofshow) values(?,?,?,?,?,?,?,?,?)");
	//sstmt.setInt(1,idseat);
	sstmt.setInt(1, movieId);
	sstmt.setInt(2, ttlgoldseats);
	sstmt.setInt(3, ttlsilverseats);
	sstmt.setInt(4, goldseatsbooked);
	sstmt.setInt(5, silverseatsbooked);
	sstmt.setDate(6,endDate );
	sstmt.setInt(7, goldavailseats);
	sstmt.setInt(8, silveravailseats);
	sstmt.setString(9, slotval[j]);
	
	seats = sstmt.executeUpdate();
}

}*/


/* String goldseats = request.getParameter("goldseatNumber");
 String silverseats = request.getParameter("silverseatNumber");
 
 int gs = (goldseats != null && !goldseats.trim().isEmpty()) 
         ? Integer.parseInt(goldseats) : 0;
     int ss = (silverseats != null && !silverseats.trim().isEmpty()) 
         ? Integer.parseInt(silverseats) : 0;*/
 
/*List<String> gs = null;
 if (goldseats != null && !goldseats.trim().isEmpty()) {
     gs = Arrays.stream(goldseats.split(","))
             .map(String::trim)
             .filter(c -> !c.isEmpty())
             .collect(Collectors.toList());
 }
 List<String> ss = null;
 if (silverseats != null && !silverseats.trim().isEmpty()) {
     ss = Arrays.stream(silverseats.split(","))
             .map(String::trim)
             .filter(c -> !c.isEmpty())
             .collect(Collectors.toList());
 }*/
