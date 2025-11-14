<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<h1>Register Here</h1>
	<form action="signup.jsp">
		<label for="first">First Name :</label>
		<input id="first" type="text" placeholder="Enter Name" name="first">
		<br><br>
		<label for="last">Last Name :</label>
		<input id="last" type="text" placeholder="Enter Last Name" name="last">
		<br><br>
		<label for="mail">Email :</label>
		<input id="mail" type="email" placeholder="Enter Email" name="em">
		<br><br>
		<label for="address">Address :</label>
		<input id="address" type="text" placeholder="Enter Address" name="address">
		<br><br>
		<label for="city">City :</label>
		<input id="city" type="text" placeholder="Enter City" name="city">
		<br><br>
		<label for="country">Country :</label>
		<input id="country" type="text" placeholder="Enter Country" name="country">
		<br><br>
		<label for="postal">Postal Code :</label>
		<input id="postal" type="number" placeholder="Enter Postal code" name="pc">
		<br><br>
		<label for="contact">Contact :</label>
		<input id="contact" type="number" placeholder="Enter Contact" name="contact">
		<br><br>
		<label for="pwd">Password :</label>
		<input id="pwd" type="password" placeholder="Enter Password" name="pass">
		<br><br>
		<label for="cpwd">Confirm Password :</label>
		<input id="cpwd" type="password" placeholder="Confirm Password" name="cpass">
		<br><br>
		<button type="submit">Sign Up</button> 
		<button type="reset">Reset</button>
	</form>
</body>
</html>