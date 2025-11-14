<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login</title>
</head>
<body>

	<form action="${pageContext.request.contextPath}/loginuser" method="post">
	<h1>Login</h1>
   <b> Email :</b> <input type="email" name="em"/> <br><br>
	<b> Password :</b> <input type="password" name="pass"/> <br><br>
	<input type="submit" value="submit"/>
	</form>

   <b>New User?</b><a href="user_registration.jsp">Sign Up</a>
    </form>
</body>
</html> 



