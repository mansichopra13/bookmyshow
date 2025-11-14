<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import="bookmyshow.SecurityCheck" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<%
try {
	SecurityCheck.adoSecCheck(request);
} catch (Exception e1) {
	// TODO Auto-generated catch block
	e1.printStackTrace();
}

HttpSession ssnadmin = request.getSession(false);
%>
	<h1>Admin Home Page</h1>
	
	<div class="admin">
	<div class="left-admin">
	
	<div class="insert">
		<button class="moviebutton"><a href="moviedetails.jsp"><b>Insert New movie</b></a></button> <br><br>
		
	</div>	
	
	<h3>Info</h3> 
	<div class="info">
		<h4>Total Tickets Booked Today :</h4>
		<h4>Total Tickets Booked Monthly :</h4>
		<h4>Total Tickets Booked Quaterly :</h4>
	</div>
	<h3>View Details</h3>
	<div class="booking">
		<button class="moviebutton"><a href="viewmovie.jsp">View by Movie</a></button> <br><br>
		<%-- <button class="moviebutton"><a href="viewlanguage.jsp">View by Language</a></button> <br><br>--%>
		
		
		<form action="viewlanguage.jsp">
		<select name="listoflang" onchange="submit()">
			<option selected disabled>View by Language</option>
			<option value="English">English</option>
			<option value="Hindi">Hindi</option>
			<option value="Punjabi">Punjabi</option>
			<option value="Others">Others</option>
		</select>
		</form> <br><br>
		
		<form action="viewcategory.jsp">
		<select name="catList" onchange="submit()">
			<option selected disabled>View by Category</option>
			<option value="Action">Action</option>
			<option value="Thriller">Thriller</option>
			<option value="Sci-Fi">Sci-Fi</option>
			<option value="Comedy">Comedy</option>
			<option value="Drama">Drama</option>
			<option value="Horror">Horror</option>
			<option value="Romance">Romance</option>
			<option value="Adventure">Adventure</option>
		</select>
		</form> <br><br>
		
		
		<button class="moviebutton"><a href="moviedetails.jsp">View Seatsbooked</a></button> <br><br>
		
		<%--<button class="moviebutton"><a href="moviedetails.jsp">View by Category</a></button> <br><br> --%>
	</div>
	</div>
	<div class="right-admin">
	
	
	
	<!-- <h3>Edit Details</h3>
	<div class="display">
		<button class="moviebutton"><a href="editmovies.jsp">Edit Movie</a></button> <br><br>
		<button class="moviebutton"><a href="editmovies.jsp">Edit Language</a></button> <br><br>
		<button class="moviebutton"><a href="editmovies.jsp">Edit Category</a></button> <br><br>
		
	</div> -->
	</div>
	
	
	</div>
	<button><a href='/bookmyshow/homepage.jsp'>Logout</a></button>
</body>
</html>

<!--<h3>Insert New movie</h3>  -->

<!-- <h3>Active Movie Show</h3>
		<p>name of active movie</p> -->
<!-- 	<script type="text/javascript">
	let btn = document.querySelector(".moviebutton");
	
	btn.addEventListener("click",function(){
		prompt("hellooo js");
	});
	</script> -->