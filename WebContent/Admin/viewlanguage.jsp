<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import="bookmyshow.DBHandler" %>
    <%@page import="java.util.List" %>
    <%@page import="bookmyshow.insertMovie" %>
     <%@page import="java.sql.SQLException" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	
	<%
	String language = request.getParameter("listoflang");
	DBHandler db = new DBHandler();
	
	%>
	<table border =1>
		<tr>
			<th>movieid</th>
			<th>moviename</th>
			<th>stars</th>
			<th>startdate</th>
			<th>enddate</th>
			<th>slot912</th>
			<th>slot1215</th>
			<th>slot1518</th>
			<th>slot1821</th>
			<th>goldprice</th>
			<th>silverprice</th>
			<th>imagename</th>
			<th>language</th>
			<th>category</th>
			
		</tr>
	
	<%
	List<insertMovie> lt;
	try {
		lt = db.getTblLanguages(language);
		for(insertMovie p : lt) {
			out.println("<tr>");
			out.println("<td>"+p.getMovieid()+"</td>");
			out.println("<td>"+p.getMoviename()+"</td>");
			out.println("<td>"+p.getStars()+"</td>");
			out.println("<td>"+p.getStartdate()+"</td>");
			out.println("<td>"+p.getEnddate()+"</td>");
			out.println("<td>"+p.getSlot912()+"</td>");
			out.println("<td>"+p.getSlot1215()+"</td>");
			out.println("<td>"+p.getSlot1518()+"</td>");
			out.println("<th>"+p.getSlot1821()+"</th>");
			out.println("<td>"+p.getGoldprice()+"</td>");
			out.println("<td>"+p.getSilverprice()+"</td>");
			out.println("<td>"+p.getImagename()+"</td>");
			out.println("<td>"+p.getLanguage()+"</td>");
			out.println("<td>"+p.getCategory()+"</td>");
			out.println("</tr>");
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	%>
	</table>
</body>
</html>