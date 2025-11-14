<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	
	<form action="${pageContext.request.contextPath}/loginadmin" method="post">
	<h1>Login</h1>
   <b> Username :</b> <input type="text" name="unm"/> <br><br>
	<b> Password :</b> <input type="password" name="pwd"/> <br><br>
	<input type="submit" value="submit"/>
	</form>
</body>
</html>