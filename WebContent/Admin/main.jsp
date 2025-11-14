<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page import="oracle.jdbc.pool.OracleDataSource"%>
<%@page import="java.sql.Connection" %>    
<%@page import="java.sql.PreparedStatement" %>
<%@page import="java.sql.SQLException" %>
<%@page import="java.sql.ResultSet" %>
<%@page import="java.util.List" %>
<%@page import="java.util.LinkedList" %> 
<%@page import="javax.servlet.http.HttpSession" %>  
<%@page import="bookmyshow.DBHandler" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<!--Authentication for admin  -->
	<%
	String strUnm = request.getParameter("unm");
	String strPwd =	request.getParameter("pwd");
	
	DBHandler db = new DBHandler();
	boolean result = db.isValidAdmin(strUnm , strPwd);
	
	if(result==true){
		HttpSession ssnadmin = request.getSession();
		ssnadmin.setAttribute("unm",strUnm);
		
		response.sendRedirect(request.getContextPath()+ "/Admin/adminhomepage.jsp");
	}
	else{
		response.sendRedirect(request.getContextPath()+ "/err");
	}
	%>


	<%-- 
	<%!
	public class DBHandler{
		PreparedStatement stmt = null;
		Connection con = null;
		
		public Connection getDBCon(){
			
			try{
				OracleDataSource ods = new OracleDataSource();
				ods.setURL("jdbc:oracle:thin:@localhost:1521:xe");
				con = ods.getConnection("book","icsd");
			}catch(SQLException e){
				e.printStackTrace();
			}
			return con;
		}
		
		public boolean isValidAdmin(String strUnm,String strPwd) {
			boolean result = false;
			Connection con = getDBCon();
			PreparedStatement stmt ;
			try {
				stmt = con.prepareStatement("select * from showadmin where username=? and password=?");
				stmt.setString(1, strUnm);
				stmt.setString(2, strPwd);
				
				ResultSet rs = stmt.executeQuery();
				if(rs.next()) {
					result=true;
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return result;
		}
		
		public boolean isValidUser(String strUnm,String strPwd) {
			boolean result = false;
			Connection con = getDBCon();
			PreparedStatement stmt ;
			try {
				stmt = con.prepareStatement("select * from showadmin where username=? and password=?");
				stmt.setString(1, strUnm);
				stmt.setString(2, strPwd);
				
				ResultSet rs = stmt.executeQuery();
				if(rs.next()) {
					result=true;
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return result;
		}
	}
	
	
	%>
	--%>
	

</body>
</html>