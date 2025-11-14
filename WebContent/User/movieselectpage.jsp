<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import="bookmyshow.DBHandler" %>
     <%@page import="java.util.List" %>
    <%@page import="bookmyshow.insertMovie" %>
     <%@page import="java.sql.SQLException" %>
     <%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.text.ParseException" %>
<%@page import="bookmyshow.SecurityCheck" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Movie Details</title>
<link type="text/css" href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">
<style>

body {
    background-color: #e9ecef;
    font-family: Arial, sans-serif;
}
.container {
    border: none;
    border-radius: 12px; 
    padding: 0;
    background-color: #ffffff;
    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1); 
    max-width: 1000px; 
    margin: 40px auto;
    overflow: hidden; 
}
h2 {
    background-color: #343a40; 
    color: #ffffff;
    padding: 15px 30px;
    margin-bottom: 0;
    font-size: 1.8rem;
    font-weight: 600;
}


.movie-form {
    display: flex;
    gap: 0; 
}
.imagepart {
    flex: 0 0 380px; 
    padding: 20px;
    background-color: #f8f9fa;
}
.imagepart img {
    height: 520px; 
    width: 100%;
    object-fit: cover;
    border-radius: 8px;
    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.15);
}
.details-section {
    flex-grow: 1;
    padding: 30px;
}


.items {
    padding-bottom: 20px;
    border-bottom: 1px solid #dee2e6;
}
.left-items {
    font-size: 1rem;
    margin-bottom: 8px;
    display: flex;
    line-height: 1.4;
}
.left-items label {
    font-weight: 700;
    color: #495057;
    flex-basis: 140px;
    padding-right: 10px;
}
.left-items p {
    margin: 0;
    color: #212529;
    font-weight: 500;
}
.left-items .price {
    color: #dc3545;
    font-size: 1.1rem;
    font-weight: 700;
}

.left-items:nth-child(2) {
    display: block;
}
.left-items:nth-child(2) label {
    display: block;
    margin-bottom: 5px;
}
.left-items:nth-child(2) p {
    padding-left: 10px;
    font-style: italic;
    font-weight: normal;
}


.userinput {
    margin-top: 20px;
    padding-top: 20px;
}
.userinput label {
    display: block;
    margin-bottom: 12px;
    font-weight: 700;
    font-size: 1.1rem;
    color: #343a40;
}
#setdate {
    max-width: 200px;
    background-color: #fff;
    cursor: default;
}
.slot-radio {
    margin-top: 10px;
    
    display: flex; 
    flex-wrap: nowrap; 
    gap: 10px; 
}
.slot-radio label {
    font-weight: normal;
    font-size: 1rem;
    display: inline-block;
   
    padding: 10px 18px; 
    border: 2px solid #ced4da; 
    border-radius: 6px; 
    cursor: pointer;
    transition: background-color 0.3s, border-color 0.3s, box-shadow 0.3s, color 0.3s;
    background-color: #f8f9fa; 
    color: #495057;
}


.slot-radio label:not(:has(input[disabled])):hover {
    background-color: #e9ecef;
    border-color: #adb5bd;
}


.slot-radio input[type="radio"]:checked + label {
    background-color: #007bff; /* Primary color for selection (Bootstrap blue) */
    color: white; /* White text for contrast */
    border-color: #007bff; /* Border matches background */
    font-weight: 600; /* Make text bolder when selected */
    /* *** Key visual improvement: Shadow to make it 'pop' *** */
    box-shadow: 0 4px 12px rgba(0, 123, 255, 0.4); 
    transform: translateY(-1px); /* Slight lift */
}


.slot-radio label:has(input[disabled]) {
    opacity: 0.4; 
    cursor: not-allowed;
    background-color: #f1f1f1;
    border-color: #e9ecef;
    color: #6c757d;
    box-shadow: none;
    transform: none;
}

button.btn-primary {
    margin-top: 30px;
    padding: 10px 30px;
    font-size: 1.2rem;
    font-weight: 600;
    border-radius: 6px;
}
</style>
</head>
<body>
<%

SecurityCheck.udoSecCheck(request);


/* String mid = request.getParameter("mid"); */
String mtitle = request.getParameter("mtitle"); 
String mdesc = request.getParameter("mdesc");   
String mimg = request.getParameter("mimg");

/* long movieid = Long.parseLong(mid); */
DBHandler db= new DBHandler();
insertMovie list = null;

String dateValueForInput = ""; 
String finalImageName = ""; 
try{
 List<insertMovie> lt = db.getTblMoviesbyimage(mimg); 
		if (lt == null || lt.isEmpty()) {
        out.println("not found ");
        return; 
    }
	list = lt.get(0);
		
String rawDateString = list.getStartdate(); 


if (rawDateString != null && !rawDateString.isEmpty()) {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = inputFormat.parse(rawDateString);
        SimpleDateFormat valueFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateValueForInput = valueFormat.format(date);  
	}
	finalImageName = (mimg != null && !mimg.isEmpty()) ? mimg : list.getImagename();
		
		}
		catch(Exception e){
			e.printStackTrace();
		}
	%>
		
<div class="container">
		<h2><%= mtitle != null ? mtitle : list.getMoviename() %></h2>
		
		<form action="selectseats.jsp" method="get" class="movie-form">
				<div class="imagepart">
					<img src="../image/<%= finalImageName %>" alt="<%=list.getMoviename()%> Poster">
				</div>
			<div class="details-section">
				<div class="items">
					 <input type="hidden" name="movieid" value="<%=list.getMovieid()%>"> 
                    <input type="hidden" name="moviename" value="<%=list.getMoviename()%>">
                    <input type="hidden" name="gold" value="<%=list.getGoldprice()%>">
                    <input type="hidden" name="silver" value="<%=list.getSilverprice()%>">
                    <input type="hidden" name="star" value="<%=list.getStars()%>">
                    <input type="hidden" name="startdate" value="<%=list.getStartdate()%>">
                    <input type="hidden" name="enddate" value="<%=list.getEnddate()%>">
					 <div class="left-items">
						<label>ID:</label> <p><%=list.getMovieid()%></p>
					</div>
					<div class="left-items">
						<label>Category:</label><p><%=list.getCategory()%></p>
					</div>
					<div class="left-items">
						<label>Language:</label><p><%=list.getLanguage()%></p>
					</div>
					<div class="left-items">
						<label>Rating:</label><p><%=list.getStars()%></p>
					</div>
					<div class="left-items">
						<label>Gold Price:</label><p class="price" name="gold">Rs. <%=list.getGoldprice()%></p>
					</div>
					<div class="left-items">
						<label>Silver Price:</label><p class="price"  name="silver">Rs. <%=list.getSilverprice()%></p>
					</div>
                    <div class="left-items">
						<label>Synopsis:</label> <p><%= mdesc != null ? mdesc : "Description not available." %></p>
					</div>
				</div>
			
			
			<div class="userinput">
				
				<label for="setdate">Date of Show:</label>
				<input type="date" id="setdate" name="showDate" value="<%=dateValueForInput %>"  class="form-control">
				
				<br>
				<label>Select Show Time:</label>
				<div class="slot-radio">
                    <input id="slot1" name="slot" type="radio" value="slot912" <%= "true".equals(list.getSlot912()) ? "" : "disabled" %> required/> <label for="slot1">9:00am - 12:00pm</label>
                    <input id="slot2" name="slot" type="radio" value="slot1215" <%= "true".equals(list.getSlot1215()) ? "" : "disabled" %> required/> <label for="slot2">12:00pm - 15:00pm</label>
                    <input id="slot3" name="slot" type="radio" value="slot1518" <%= "true".equals(list.getSlot1518()) ? "" : "disabled" %> required/> <label for="slot3">15:00pm - 18:00pm</label>
                    <input id="slot4" name="slot" type="radio" value="slot1821" <%= "true".equals(list.getSlot1821()) ? "" : "disabled" %> required/> <label for="slot4">18:00pm - 21:00pm</label>
				</div>
			</div>

			<button type="submit" class="btn btn-primary">Proceed to Seat Selection</button>
		</div>
		</form>
		
	</div>
		
<script type="text/javascript" src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
</body>
</html>