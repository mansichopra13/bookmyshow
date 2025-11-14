<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<link type="text/css" href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<!-- <link rel="stylesheet" type="text/css" href="css/style.css" />  -->
<style>
*{
margin:0;
padding:0;
}
.navbar{
height:100px;
width:90vw;
display:flex;
justify-content:space-between;
margin:10px; 
padding:10px
}
.top{
height:50px;
width:95vw;
display:flex;
justify-content:space-between;
}
.top-left{
display:flex;
justify-content:space-between;
}
.top-right{
display:flex;
justify-content:space-between;}
.bottom{
height:100px;
width:100vw;
display:flex;
justify-content:space-between;
}
.bottom-left ul{
display:flex;
justify-content:space-between;
}
.bottom-right ul{
display:flex;
justify-content:space-between;
margin-right:30px;
}
.bottom-left ul li{
margin:5px;
list-style:none;
}
.bottom-right ul li{
margin-right:15px;
list-style:none;
}
.logo img{
margin-top:-25px;
height:100px;
width:100px;
border-radius:10px;
}
.btn-group button{
margin:10px;
height:35px;
}
.search{
margin:0px;
padding:0px;
height:30px;
width:50px;
}
.search input{
padding:5px;
width:400px;
}
.city {
margin:10px;
padding:5px;
}
.header.carousel-item img{
height:200px;
width:700px;
border-radius:20px;
}
.recommended{
margin-left:80px ;
margin-top:30px;

}
.live-events{
margin-left:80px ;
margin-top:100px;

}

.inner.card{
margin:20px;
width:600px;
}
.inner.card img{
margin:20px;
width:600px;
border-radius:10px;
}
.inner{
height:350px;
width:1000px;
display:flex;
justify-content:space-around;
}
</style>

</head>
<body>

	<div class="homepage">
		<div class="navbar ">
			<nav >
			
			<div class="top">
			
				<div class="top-left">
					<div class="logo">
						
						<img src="image/logo.png">
					</div>
					<div class="search">
						<input type="search" placeholder="Search For Movies,Events,Plays,Sports and Activities">
					</div>
				</div>
				
				<div class="top-right">
				
					<div class="location">
						<select class="city">
							<option value="delhi" selected>Delhi NCR</option>
							<option value="mumbai">Mumbai</option>
							<option value="hyderabad">Hyderabad</option>
						</select>
					</div>
					
					<div class="btn-group">
  						<button type="button" class="btn m-10 btn-danger dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
    					Sign In
  						</button>
  						<ul class="dropdown-menu">
    						<li><a class="dropdown-item" href="Admin/adminlogin.jsp">Admin</a></li>
    						<li><hr class="dropdown-divider"></li>
    						<li><a class="dropdown-item" href="User/userlogin.jsp">User</a></li>
 				 		</ul>
					</div>
					
				</div>
				
			</div>
			
			
			<div class="bottom">
				<div class="bottom-left">
				
					<div class="nav-list">
						<ul>
							<li>Movies</li>
							<li>Stream</li>
							<li>Events</li>
							<li>Plays</li>
							<li>Sports</li>
							<li>Activities</li>
						</ul>				
					</div>
					
				</div>
				<div class="bottom-right">
					<div class="nav-list">
						<ul>
							<li>ListYourShow</li>
							<li>Corporates</li>
							<li>Offers</li>
							<li>Gift Cards</li>
						</ul>
					</div>
				</div>
			</div>
			
			
			</nav>
		</div>
		
		<div class="header">
			<div id="carouselExampleControls" class="carousel slide" data-bs-ride="carousel">
  				<div class="carousel-inner">
    				<div class="carousel-item active">
      					<img src="image/bms1.jpeg" class="d-block w-100" alt="...">
    				</div>
    				<div class="carousel-item">
     					 <img src="image/bms2.jpg" class="d-block w-100" alt="...">
    				</div>
    				<div class="carousel-item">
      					<img src="image/bms3.jpeg" class="d-block w-100" alt="...">
    				</div>
    				<div class="carousel-item">
     					 <img src="image/bms4.jpg" class="d-block w-100" alt="...">
    				</div>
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
		
		<div class="recommended">
			<h3>Recommended Movies</h3>
			<div class="inner">
			<div class="card" style="width: 18rem;">
  				<img src="image/thamma.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example.</p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			
			<div class="card" style="width: 18rem;">
  				<img src="image/dora.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example.</p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			
			<div class="card" style="width: 18rem;">
  				<img src="image/jolly.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example </p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			
			<div class="card" style="width: 18rem;">
  				<img src="image/scary.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example </p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			
			<div class="card" style="width: 18rem;">
  				<img src="image/thamma.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example</p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			</div>
		</div>
		
		<div class="horizontal-image">
			<img src="">
		</div>
		
		<div class="live-events">
		<h3>The Best of Live Events</h3>
		<div class="inner">
			<div class="card" style="width: 18rem;">
  				<img src="image/jolly.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example</p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			
			<div class="card" style="width: 18rem;">
  				<img src="image/dora.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example </p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			
			<div class="card" style="width: 18rem;">
  				<img src="image/thamma.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example .</p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			
			<div class="card" style="width: 18rem;">
  				<img src="image/scary.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example.</p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			
			<div class="card" style="width: 18rem;">
  				<img src="image/dora.jpeg" class="card-img-top" alt="...">
  			<div class="card-body">
    			<h5 class="card-title">Card title</h5>
   			 	<p class="card-text">Some quick example .</p>
    			<a href="#" class="btn btn-primary">Go somewhere</a>
  			</div>
			</div>
			</div>
		</div>
		
		
		<div class="footer">
			footer
		</div>
		
		
		
		
		
	</div>
	
	
	
<script type="text/javascript" src="WebContent/js/app.js"></script>
<script type="text/javascript" src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</body>
</html>