<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import="bookmyshow.DBHandler" %>
<%@page import="java.sql.Connection" %>    
<%@page import="java.sql.PreparedStatement" %>
<%@page import="java.sql.SQLException" %>
<%@page import="java.sql.ResultSet" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<h1>Registered Successfully!</h1>
<%
	try{
		
		
         
	String first = request.getParameter("first");
	String last = request.getParameter("last");
	String fullname = first + " " + last;
	String email = request.getParameter("em");
	String address = request.getParameter("address");
	String city = request.getParameter("city");
	String country = request.getParameter("country");
	
	long pc = Long.parseLong(request.getParameter("pc"));
	long contact = Long.parseLong(request.getParameter("contact"));
	
	String pass = request.getParameter("pass");
	
	 HttpSession ssnuser = request.getSession(true);
     ssnuser.setAttribute("fullname", fullname);
     ssnuser.setAttribute("contact", contact);
     ssnuser.setAttribute("em", email);
     
	DBHandler db = new DBHandler();
	
	Connection con = db.getDBCon();
	PreparedStatement stmt = null;
	
	stmt = con.prepareStatement("insert into showuser values(?,?,?,?,?,?,?,?,?)");
	
	stmt.setString(1,first);
	stmt.setString(2,last);
	stmt.setString(3,email);
	stmt.setString(4,address);
	stmt.setString(5,city);
	stmt.setString(6,country);
	stmt.setLong(7,pc);
	stmt.setLong(8,contact);
	stmt.setString(9,pass);
	
	
	int result = stmt.executeUpdate();
    
    if (result > 0) {
        out.println("<h1>Registered Successfully!</h1>");
   
        response.sendRedirect(request.getContextPath() + "/User/userhomepage.jsp");
    } else {
        out.println("<h1>Registration Failed!</h1>");
        out.println("<p><a href='user_registration.jsp'>Try Again</a></p>");
    }
	
	}
	catch(SQLException e ){
		e.printStackTrace();
	}

%>
</body>
</html>


<%-- 
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page import="bookmyshow.DBHandler" %>
<%@page import="java.sql.Connection" %>    
<%@page import="java.sql.PreparedStatement" %>
<%@page import="java.sql.SQLException" %>
<%@page import="java.sql.ResultSet" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Registration</title>
</head>
<body>
<%
    try {
        String first = request.getParameter("first");
        String last = request.getParameter("last");
        String fullname = first + " " + last; // Added space between first and last name
        String email = request.getParameter("em");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String country = request.getParameter("country");
        
        long pc = Long.parseLong(request.getParameter("pc"));
        long contact = Long.parseLong(request.getParameter("contact"));
        
        String pass = request.getParameter("pass");
        
        // Create or get session (use true or no parameter to create if doesn't exist)
        HttpSession ssnuser = request.getSession(true);
        
        // Set session attributes
        ssnuser.setAttribute("fullname", fullname);
        ssnuser.setAttribute("contact", contact);
        ssnuser.setAttribute("em", email);
        
        // Insert into database
        DBHandler db = new DBHandler();
        Connection con = db.getDBCon();
        PreparedStatement stmt = null;
        
        try {
            stmt = con.prepareStatement("INSERT INTO showuser VALUES(?,?,?,?,?,?,?,?,?)");
            
            stmt.setString(1, first);
            stmt.setString(2, last);
            stmt.setString(3, email);
            stmt.setString(4, address);
            stmt.setString(5, city);
            stmt.setString(6, country);
            stmt.setLong(7, pc);
            stmt.setLong(8, contact);
            stmt.setString(9, pass);
            
            int result = stmt.executeUpdate();
            
            if (result > 0) {
                out.println("<h1>Registered Successfully!</h1>");
                out.println("<p>Welcome, " + fullname + "!</p>");
                out.println("<p>Redirecting to homepage...</p>");
                
                // Redirect after 2 seconds
                response.setHeader("Refresh", "2; URL=" + request.getContextPath() + "/User/userhomepage.jsp");
            } else {
                out.println("<h1>Registration Failed!</h1>");
                out.println("<p><a href='register.jsp'>Try Again</a></p>");
            }
            
        } finally {
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        
    } catch (NumberFormatException e) {
        out.println("<h1>Error: Invalid number format</h1>");
        out.println("<p>Please check your postal code and contact number.</p>");
        out.println("<p><a href='register.jsp'>Go Back</a></p>");
        e.printStackTrace();
    } catch (SQLException e) {
        out.println("<h1>Database Error!</h1>");
        out.println("<p>Error: " + e.getMessage() + "</p>");
        out.println("<p><a href='register.jsp'>Try Again</a></p>");
        e.printStackTrace();
    } catch (Exception e) {
        out.println("<h1>Error occurred during registration!</h1>");
        out.println("<p>Error: " + e.getMessage() + "</p>");
        out.println("<p><a href='register.jsp'>Try Again</a></p>");
        e.printStackTrace();
    }
%>
</body>
</html> --%>