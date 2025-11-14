<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="bookmyshow.SecurityCheck" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert New Movie</title>
</head>
<body>
<h2>Insert New Movie Details</h2>
<%
try {
	SecurityCheck.adoSecCheck(request);
} catch (Exception e1) {
	// TODO Auto-generated catch block
	e1.printStackTrace();
}

HttpSession ssnadmin = request.getSession(false);
%>
 <form id="moviesform" action="${pageContext.request.contextPath}/movies" method="post"> 
<!-- <form id="moviesform" action="processingMovieDetails.jsp" method="post">     -->

<label for="movName">Movie Name:</label>
<input id="movName" name="moviename" type="text" placeholder="Enter Movie Name" required/>

<label for="star">Star Rating (1-5):</label>
<input type="text" id="star" name="star" min="1" max="5" placeholder="Enter Rating 1-5" required/>

<label for="movSDate">Start Date:</label>
<input id="movSDate" name="startdate" type="date" placeholder="Enter Starting Date" required/>

<label for="movEDate">End Date:</label>
<input id="movEDate" name="enddate" type="date" placeholder="Enter End Date" required/>

<hr/>

<input type="hidden" id="categories_hidden" name="categories" value=""/>
<label>Categories (Select one or more):</label>
<div class="checkbox-group">
    <label><input type="checkbox" name="category_check" value="Action"/> Action</label>
    <label><input type="checkbox" name="category_check" value="Thriller"/> Thriller</label>
    <label><input type="checkbox" name="category_check" value="Sci-Fi"/> Sci-Fi</label>
    <label><input type="checkbox" name="category_check" value="Comedy"/> Comedy</label>
    <label><input type="checkbox" name="category_check" value="Drama"/> Drama</label>
    <label><input type="checkbox" name="category_check" value="Horror"/> Horror</label>
    <label><input type="checkbox" name="category_check" value="Romance"/> Romance</label>
    <label><input type="checkbox" name="category_check" value="Adventure"/> Adventure</label>
</div>
<hr/>

<div class="slotstr" name="slotstr">
<label>Slot 9:00 AM - 12:00 PM:</label>
<div class="radio-group">
    <label><input id="slot1_true" name="slot912" type="radio" value="true" required/> True</label>
    <label><input id="slot1_false" name="slot912" type="radio" value="false" required/> False</label>
</div>

<label>Slot 12:00 PM - 15:00 PM:</label>
<div class="radio-group">
    <label><input id="slot2_true" name="slot1215" type="radio" value="true" required/> True</label>
    <label><input id="slot2_false" name="slot1215" type="radio" value="false" required/> False</label>
</div>

<label>Slot 15:00 PM - 18:00 PM:</label>
<div class="radio-group">
    <label><input id="slot3_true" name="slot1518" type="radio" value="true" required/> True</label>
    <label><input id="slot3_false" name="slot1518" type="radio" value="false" required/> False</label>
</div>

<label>Slot 18:00 PM - 21:00 PM:</label>
<div class="radio-group">
    <label><input id="slot4_true" name="slot1821" type="radio" value="true" required/> True</label>
    <label><input id="slot4_false" name="slot1821" type="radio" value="false" required/> False</label>
</div>
</div>
<hr/>

<label for="Gold">Gold Price:</label>
<input id="Gold" name="gp" type="number" placeholder="Enter Gold Price" required/>

<label for="Silver">Silver Price:</label>
<input id="Silver" name="sp" type="number" placeholder="Enter Silver Price" required/>

<label for="Image">Image Name (e.g., image.jpg):</label>
<input id="Image" name="imagename" type="text" placeholder="Enter Movie Image filename" required/>

<label>Language:</label>
<div class="radio-group">
    <label><input id="lan_hindi" name="language" type="radio" value="Hindi" required/> Hindi</label>
    <label><input id="lan_english" name="language" type="radio" value="English" required/> English</label>
    <label><input id="lan_punjabi" name="language" type="radio" value="Punjabi" required/> Punjabi</label>
    <label><input id="lan_other" name="language" type="radio" value="Other" required/> Others</label>
</div>

<button type="submit">Submit Movie</button>
</form>

<script>


document.getElementById('moviesform').addEventListener('submit', function(event) {
 

 const categoryCheckboxes = document.querySelectorAll('input[name="category_check"]:checked');
 const categoriesArray = Array.from(categoryCheckboxes).map(cb => cb.value);
 

 document.getElementById('categories_hidden').value = categoriesArray.join(','); 
 

 if (categoriesArray.length === 0) {
     event.preventDefault(); 
     alert("Please select at least one movie category.");
     return;
 }
 
 const rating = document.getElementById('star');
 const gold = document.getElementById('Gold');
 const silver = document.getElementById('Silver');
 

 if (!rating || !gold || !silver) {
     console.error("Form element missing! Check IDs.");
     event.preventDefault(); 
     return;
 }

 const goldValue = Number(gold.value);
 const silverValue = Number(silver.value);
 const ratingValue = Number(rating.value);


 if (goldValue <= silverValue) {
     event.preventDefault();
     alert("Gold Price must be strictly higher than Silver Price.");
     gold.value = '';
     silver.value = '';
     gold.focus();
     return;
 }


 if (isNaN(ratingValue) || ratingValue > 5 || ratingValue < 1) {
     event.preventDefault();
     alert("Rating must be a number in the 1-5 range.");
     rating.value = '';
     rating.focus();
     return; 
 }

});

const allCategoryCheckboxes = Array.from(document.querySelectorAll('input[name="category_check"]'));

allCategoryCheckboxes.forEach(checkbox => {
 checkbox.addEventListener('change', function(e) {
     const checkedBoxes = allCategoryCheckboxes.filter(chk => chk.checked);
     
     
     if (checkedBoxes.length > 2) {
         e.target.checked = false; 
         alert("You can select only two categories.");
     }
 });
});


</script>
</body>
</html>


