<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="bookmyshow.SecurityCheck" %>
    <%@page import="bookmyshow.alreadybooked" %> 
    <%@page import="java.util.ArrayList" %>
   
<!DOCTYPE html>
<html lang="en">
<head>
    </head>
<body>

<%

	SecurityCheck.udoSecCheck(request);


    String movieid = request.getParameter("movieid");
    String moviename = request.getParameter("moviename");
    String goldprice = request.getParameter("gold");
    String silverprice = request.getParameter("silver");
    String showdate = request.getParameter("showDate");
    String selectedSlot = request.getParameter("slot");
    String star = request.getParameter("star");
    String startdate = request.getParameter("startdate");
    String enddate = request.getParameter("enddate");
    String imagename = request.getParameter("imagename");
    String language = request.getParameter("language");
    String categories = request.getParameter("categories");
    
    HttpSession ssnuser = request.getSession(false);
    if(ssnuser == null){
        response.sendRedirect("userlogin.jsp");
        return;
    }
   
        
		
    	
%>

<div class="container">
    <div class="values">
    <h5>Movie Id :&nbsp;&nbsp;<%=movieid %></h5>
    <h5>Date of Show :&nbsp;&nbsp;<%=showdate %></h5>
    <h5>Selected Slot :&nbsp;&nbsp;<%=selectedSlot %></h5>
    </div>
    
    
    
   <!--  <form action="processingMovieDetails.jsp" method="POST" class="form-container" id="seats"> -->
    <form action="${pageContext.request.contextPath}/seats" method="get" class="form-container" id="seats" onsubmit="my()">    
        <input type="hidden" name="movieid" value="<%= movieid %>">
        <input type="hidden" name="moviename" value="<%= moviename %>">
        <input type="hidden" name="goldprice" value="<%= goldprice %>">
        <input type="hidden" name="silverprice" value="<%= silverprice %>">
        <input type="hidden" name="showdate" value="<%= showdate %>">
        <input type="hidden" name="slot" value="<%= selectedSlot %>">
		<input type="hidden" name="star" value="<%= star %>">
		<input type="hidden" name="startdate" value="<%= startdate %>">
		<input type="hidden" name="enddate" value="<%= enddate %>">
		
		<%
   
%>
		
        <div class="gold">
            <h2>Gold Tickets(G1 - G50)</h2>
           
            <div class="grid-container">
                <%
              
                for (int i = 1; i <= 50; i++) { 
                	
                    String displayId= "G"+i;
                    String numericValue= String.valueOf(i);
                    
                    alreadybooked ab= new alreadybooked();
                    boolean goldbookedornot=ab.goldbooked( request,moviename ,showdate,selectedSlot,numericValue);
              
                %>
                <div class="ticket-item">
              
                    <input type="checkbox" id="<%= displayId %>" <%= goldbookedornot ?"checked  disabled" :"" %> name="goldseats" value="<%= numericValue %>" />
                    <label for="<%= displayId %>" > <%= displayId %></label>
                </div>
                <%
                }
                %>
            </div>
        </div>

        <div class="silver">
            <h2>Silver Seats(S1 - S50)</h2>
          
            <div class="grid-container">
                <%
                for (int i = 1; i <= 50; i++) { 
                	
                    String displayId= "S" + i;
                    String numericValue= String.valueOf(i);
                  
                    alreadybooked ab = new alreadybooked();
                    boolean silverbookedornot=ab.silverbooked(request,moviename,showdate,selectedSlot,numericValue);
                %>
                <div class="ticket-item">
               
                    <input type="checkbox"  id="<%= displayId %>" <%= silverbookedornot ?"checked  disabled" :"" %>  name="silverseats" value="<%= numericValue %>" />
                    <label for="<%= displayId %>"> <%= displayId %></label>
                </div>
                <%}%>
            </div>
        </div>
        
        <button type="submit" class="submit-button">Confirm Selection</button>

    </form>
    
    </div>
    
    
    
    
<script type="text/javascript">
		
const seatForm =document.getElementById('seats')

seatForm.addEventListener('submit', function(e) {
    const goldCheckboxes = document.querySelectorAll('input[name="goldseats"]:checked');
    const silverCheckboxes = document.querySelectorAll('input[name="silverseats"]:checked');
   
    
    if (goldCheckboxes.length === 0 && silverCheckboxes.length === 0) {
        e.preventDefault(); 
        alert("Please select at least one seat.");
        return false;
    }
    
});

/* document.addEventListener('DOMContentLoaded', function() {
    var submitButton = document.getElementById('seats');
    if (submitButton) {
        submitButton.addEventListener('click', function() {
            this.disabled = true;
        });
    }
}); */




</script> 
</body>
</html>