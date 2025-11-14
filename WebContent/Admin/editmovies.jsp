<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<h1>Edit Movie Details Here</h1>
	<!-- int movieid;
	String moviename ;
	String stars;
	String startdate ;
	String enddate ;
	String slot912;
	String slot1215 ;
	String slot1518;
	String slot1821 ;
	int goldprice;
	int silverprice;
	String imagename;
	String language; 
	
	package controller;


import java.io.IOException;
import java.io.PrintWriter;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import db.DBHandler;
import exceptions.ICSDException;
import model.productModel;
import security.SecurityCheck;

@WebServlet("/ProductPage")
public class ProductPage extends HttpServlet {
	private static final long serialVersionUID = 1L;
    

//	public static LinkedList<productModel> updatelist(int pid, LinkedList<productModel> lt,
//            HttpServletRequest request, HttpServletResponse response) throws IOException {
//		PrintWriter out=response.getWriter();
//		
//		
//			for(productModel p : lt) {
//				
//				 p.getQty();
//				quant++;
//				
//				
//			}
//		
//	
//response.sendRedirect(request.getContextPath() + "/AddToCart?pid=" + pid);
//
//return (LinkedList<productModel>) lt;
//}

  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		
		try {
			
			int catid = Integer.parseInt(request.getParameter("catid"));
			DBHandler db = new DBHandler();
			SecurityCheck.doSecCheck(request);
			//valid user
			
			
			out.println("<html><head><title></title></head>");
			out.println("<body>");
			
			out.println("<table border='1'>");
			out.println("<thead>");
			out.println("<tr>");
			out.println("<th>catId</th>");
			out.println("<th>proId</th>");
			out.println("<th>proName</th>");
			out.println("<th>proDesc</th>");
			out.println("<th>proImgUrl</th>");
			out.println("<th>proImg</th>");
			out.println("<th>qty</th>");
			out.println("<th>price</th>");
			out.println("<th>Add to cart</th>");
			out.println("</tr>");
			out.println("</thead>");
			out.println("<tbody>");

			List<productModel> lt;
			try {
				lt = db.getTblProduct(catid);
				for(productModel p : lt) {
					out.println("<tr>");
					out.println("<td>"+p.getCategoryId()+"</td>");
					out.println("<td>"+p.getProdId()+"</td>");
					out.println("<td>"+p.getProductName()+"</td>");
					out.println("<td>"+p.getProductDesc()+"</td>");
					out.println("<td>"+p.getProdImgUrl()+"</td>");
//					out.println("<td>"+p.getProdImgUrl()+"</td>");
					out.println("<td><img src='imagess/"+p.getProdImgUrl()+"'></td>");
					out.println("<td>"+p.getQty()+"</td>");
					out.println("<td>"+p.getPrice()+"</td>");
					out.println("<th><a href='AddToCart?pid="+p.getProdId()+"'>Add to cart </a></th>");
					out.println("</tr>");
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
			
//			out.println("</tr>");
			out.println("</tbody>");
			out.println("</table>");
			
			out.println("product page ....");
			out.println("</body>");
			out.println("</html>");
			
		} catch (ICSDException e) {
			
			//invalid user
			out.println("<html><head><title></title></head>");
			
			out.println("<body>");
			
			out.println("<a href='LoginPage.html'>"+e.getMessage()+"</a>");
			out.println("</body>");
			out.println("</html>");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
	
	-->
	
	<table>
		
	</table>
</body>
</html>

