<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@page import="bookmyshow.DBHandler" %>
     <%@page import="java.util.List" %>
    <%@page import="bookmyshow.insertMovie" %>
     <%@page import="java.sql.SQLException" %>
     <%@page import="bookmyshow.SecurityCheck" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<link type="text/css" href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<style>
.header{
width:60vw;
height:80vh;
}
.carousel-item img{
height:400px;
width:600px;
border-radius:10px;
}
.latest{
display:flex;
align-items:center;
justify-content:center;
flex-direction:column;
}
.recommended{
margin-left:80px ;
margin-top:30px;
margin-right:80px;

}
.inner{
display:flex;
justify-content:space-between;}

.but{
border:none;
}
</style>

</head>
<body>
<!-- 	DBHandler objDH=new DBHandler();
			List<categoryModel> lst=objDH.getTblCategory();
			for (categoryModel obj : lst) 
			{
//				out.println("<tr>");
//				out.println("<form  action ='ProductPage' method='post'>");
//				out.println("<td><input type='hidden'class='btn' name='catid' value='"+obj.getCategoryId()+"'/>"+obj.getCategoryId()+"</td>");
//				out.println("<td>"+obj.getCategoryName()+"</td>");
//				out.println("<td><button type=\\\"submit\\\" >"+obj.getCategoryImgUrl()+"</button></td>");
//				out.println("<td><img src='imagess/"+obj.getCategoryImgUrl()+"' height=\"40px\" width=\"40px\"></td>");
//				out.println("<td>"+obj.getCategoryDesc()+"</td>");
//                out.println("</form>");
//				out.println("</tr>");	
				
//				orrrrrr
				
				out.println("<tr>");
				out.println("<td>"+obj.getCategoryId()+"</td>");
				out.println("<td><a href='ProductPage?catid="+obj.getCategoryId()+"'>"+obj.getCategoryName()+"</td>");
				out.println("<td>"+obj.getCategoryImgUrl()+"</td>");
				out.println("<td><img src='imagess/"+obj.getCategoryImgUrl()+"'></td>");
				out.println("<td>"+obj.getCategoryDesc()+"</td>");
				out.println("</tr>");
				
			} -->


<%
SecurityCheck.udoSecCheck(request);


/* 	if (lt == null || lt.isEmpty()) {
	out.println("not found ");
	return; 
	}
	list = lt.get(0); */
	
/* try{	
}catch(Exception e){
	e.printStackTrace();
} */




%>

	

	<h1>User Home Page</h1>
	<div class="latest">
			<div class="header">
			<div id="carouselExampleControls" class="carousel slide" data-bs-ride="carousel">
  				<div class="carousel-inner">
  				
  				<form action="movieinfo" method="post">
    				<div class="carousel-item active">
    				
      					<img src="../image/thamma.jpeg"  class="d-block w-100" alt="...">
      					
    				</div>
    				<div class="carousel-item">
     					 <img src="../image/dora.jpeg" class="d-block w-100" alt="...">
    				</div>
    				<div class="carousel-item">
      					<img src="../image/scary.jpeg" class="d-block w-100" alt="...">
    				</div>
    			</form>
  			</div>
  					
  					<button class="carousel-control-prev" type="button" data-bs-target="#carouselExampleControls" data-bs-slide="prev">
    					<span class="carousel-control-prev-icon" aria-hidden="true"></span>
    					<span class="visually-hidden">Previous</span>
 					 </button>
 					 <button class="carousel-control-next" type="button" data-bs-target="#carouselExampleControls" data-bs-slide="next">
    					<span class="carousel-control-next-icon" aria-hidden="true"></span>
   						<span class="visually-hidden">Next</span>
  					</button>
			</div>
		</div>
	</div>
	<h3>Top 5 Star Movies</h3>
	<div class="recommended">
			
			<div class="inner">
			
			<%
			DBHandler db = new DBHandler();
			insertMovie list = null;
			List<insertMovie> tblm = db.getTblMovies(); 
				for(insertMovie i :tblm){
			%>		
					<form action="movieselectpage.jsp" onchange="submit()">
			<button class="but">
			<div class="card" style="width: 18rem;">
			<input type="hidden" name="mimg" value="<%=i.getImagename() %>">
				<input type="hidden"  name="mtitle" value="<%=i.getMoviename() %>">
				
  				<img src="../image/<%=i.getImagename() %>"  class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title" value="<%=i.getMoviename() %>"><%=i.getMoviename() %></h5>
   			 	
    			
  			</div>
			</div>
			</button>
			</form>
				<% }
			%>
			<form action="movieselectpage.jsp" onchange="submit()">
			<button class="but">
			<div class="card" style="width: 18rem;">
			<input type="hidden" name="mimg" value="dragon.jpeg">
				<input type="hidden"  name="mtitle" value="dragon">
				
				
  				<img src="../image/dragon.jpeg"  class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title" value="dragon">dragon</h5>
   			 
  			</div>
			</div>
			</button>
			</form> 
			
			
			
			<form action="movieselectpage.jsp" onchange="submit()">
			<button class="but">
			<div class="card" style="width: 18rem;">
			<input type="hidden" name="mimg" value="dragon.jpeg">
				<input type="hidden"  name="mtitle" value="dragon">
				<!-- <input type="hidden"  name="mdate" value="30 Oct 2025"> -->
				<!-- <input type="hidden" name="mid" value="69"> -->
				
  				<img src="../image/dragon.jpeg"  class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title" value="dragon">dragon</h5>
   			 	<!-- <p class="card-text" value="30 Oct 2025">30 Oct 2025</p> -->
    			
  			</div>
			</div>
			</button>
			</form> 
			
			<form action="movieselectpage.jsp" onchange="submit()">
			<button class="but">
			<div class="card" style="width: 18rem;">
			<input type="hidden" name="mimg" value="jolly.jpeg">
				<input type="hidden"  name="mtitle" value="Jolly LLB3">
				<!-- <input type="hidden"  name="mdate" value="24 Oct 2025"> -->
				<!-- <input type="hidden" name="mid" value="60"> -->
				
  				<img src="../image/jolly.jpeg"  class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title" value="Jolly LLB3">Jolly LLB3</h5>
   			 	<!-- <p class="card-text" value="24 Oct 2025">24 Oct 2025</p> -->
    			<!--<a href="movieselectpage.jsp" class="btn btn-primary">Go somewhere</a> -->
  			</div>
			</div>
			</button>
			</form>
			<form action="movieselectpage.jsp" onchange="submit()">
			<button class="but">
			<div class="card" style="width: 18rem;">
				<input type="hidden" name="mimg" value="dora.jpeg">
				<input type="hidden"  name="mtitle" value="Ek Deewana">
				<!-- <input type="hidden"  name="mdate" value="28 Oct 2025"> -->
				<!-- <input type="hidden" name="mid" value="63"> -->
				
  				<img src="../image/dora.jpeg"  class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title" value="dora">Dora</h5>
   			 	<!-- <p class="card-text" value="28 Oct 2025">28 Oct 2025</p> -->
    			<!--<a href="movieselectpage.jsp" class="btn btn-primary">Go somewhere</a> -->
  			</div>
			</div>
			</button>
			</form>
			
			<form action="movieselectpage.jsp" onchange="submit()">
			<button class="but">
			<div class="card" style="width: 18rem;">
				<input type="hidden" name="mimg" value="scary.jpeg">
				<input type="hidden"  name="mtitle" value="Bahubali">
				<!-- <input type="hidden"  name="mdate" value="15 Oct 2025"> -->
				<!-- <input type="hidden" name="mid" value="66"> -->
			
				
  				<img src="../image/scary.jpeg"  class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title" >Scary</h5>
   			 	<!-- <p class="card-text"  value="15 Oct 2025">15 Oct 2025</p> -->
    			<!--  <a href="movieselectpage.jsp?" class="btn btn-primary">Go somewhere</a>-->
  			</div>
			</div>
			</button>
			</form>
			
			</div>
			<button><a href='/bookmyshow/homepage.jsp'>Logout</a></button>
		</div>
		
	<script type="text/javascript" src="WebContent/js/app.js"></script>
<script type="text/javascript" src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</body>
</html>


<!-- <div class="card" style="width: 18rem;">
  				<img src="../image/b4.jpg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example </p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div> -->
			
			
			<!-- <form action="movieselectpage.jsp" onchange="submit()">
			<button class="but">
			<div class="card" style="width: 18rem;">
			<input type="hidden" name="mimg" value="dragon.jpeg">
				<input type="hidden"  name="mtitle" value="dragon">
				<input type="hidden"  name="mdate" value="30 Oct 2025">
				<input type="hidden" name="mid" value="69">
				
  				<img src="../image/dragon.jpeg"  class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title" value="dragon">dragon</h5>
   			 	<p class="card-text" value="30 Oct 2025">30 Oct 2025</p>
    			
  			</div>
			</div>
			</button>
			</form>  -->
			
			<!-- <form action="movieselectpage.jsp" onchange="submit()">
			<button class="but">
			<div class="card" style="width: 18rem;">
			<input type="hidden" name="mimg" value="thamma.jpeg">
				<input type="hidden"  name="mtitle" value="Thamma">
				<input type="hidden"  name="mdate" value="30 Oct 2025">
				<input type="hidden" name="mid" value="69">
				
  				<img src="../image/thamma.jpeg"  class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title" value="Thamma">Thamma</h5>
   			 	<p class="card-text" value="30 Oct 2025">30 Oct 2025</p>
    			
  			</div>
			</div>
			</button>
			</form>  -->
			
			<!-- /* 	out.println("<html><head><title>userhomepage</title></head>");
					out.println("<body>");
					out.println("<form action=movieselectpage.jsp>");
					
					out.println("<form>");
					out.println("</body>");
					out.println("</html>"); */ -->