<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%

    String[] selectedGoldSeatIds = request.getParameterValues("goldseats"); 
    String[] selectedSilverSeatIds = request.getParameterValues("silverseats");
    
    int goldcount = (selectedGoldSeatIds != null ) ? selectedGoldSeatIds.length:0;
    int silvercount = (selectedSilverSeatIds != null ) ? selectedSilverSeatIds.length:0;
    
    
    if(goldcount>0){
    	for (int i = 0; i < selectedGoldSeatIds.length; i++) {
            out.print("Gold seats :" + selectedGoldSeatIds[i]);
            
        }
    }
    
    
    if(silvercount>0){
    	for (int i = 0; i < selectedSilverSeatIds.length; i++) {
            out.print("silver seats :" + selectedSilverSeatIds[i]);
           
        }
    }
    
        
    
    
    
    /* request.setAttribute("goldseatNumber", selectedGoldSeatIds);
    request.setAttribute("silverseatNumber", selectedSilverSeatIds); */
    
   
     /*   request.getRequestDispatcher("/movies_insert").forward(request, response);*/
	
	%>
</body>
</html>