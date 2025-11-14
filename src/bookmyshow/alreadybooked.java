package bookmyshow;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;



public class alreadybooked  {
	
       
 
	public static boolean goldbooked(HttpServletRequest request,String moviename,String showdate,String selectedSlot,String numericValue) throws ServletException, IOException {
		HttpSession ssnuser = request.getSession(false);
	    
	    DBHandler db = new DBHandler();
	    
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	        java.sql.Date showDate = null;

	        try {
	            if (showdate !=null && !showdate.isEmpty()) {
	                showDate = new java.sql.Date(sdf.parse(showdate).getTime());
	            }
	        } catch (ParseException e) {
	           
	            e.printStackTrace();
	            
	        }
	        
			List<java.sql.Date> showDates = (List<java.sql.Date>) ssnuser.getAttribute("showDatesList");
			if(showDates == null || showDates.isEmpty()) {
			showDates = List.of(showDate);
			}
	    	
	    	Connection con =null;
	    	PreparedStatement tmt = null;
	    	ResultSet res =null;
	    	try{
	    		con =  db.getDBCon();
	    		 for (java.sql.Date date : showDates) {
	    			 
	    			 tmt = con.prepareStatement("select goldseatsbooked from tblseatsbooked where moviename=? and dateofshow=? and slotofshow=?");
	    			 tmt.setString(1,moviename);
	    			 tmt.setDate(2,date);
	    			 tmt.setString(3,selectedSlot);
	    			 res=tmt.executeQuery();
	    			 
	    			 while(res.next()){
		    			String goldnumbers= res.getString("goldseatsbooked");
		    			
		    			 if(goldnumbers !=null ) {
		    				 
		    				 String[] goldseatsarr =goldnumbers.split(",");
		    				
		    				 for(String gs:goldseatsarr) {
		    					 
		    					 if(gs.trim().equals(numericValue)) {
		    	    				 return true;
		    	    			 }
		    					 
		    				 }
		    			 }
		    			 
						 
					 }
	    	
	    		 }
	    		 
	    	}catch(Exception e){
	    		e.printStackTrace();
	    	}finally {
	    		try {
	    			if(res!=null)res.close();
	    			if(tmt!=null)tmt.close();
	    			if(con!=null)con.close();
	    		}catch(Exception e) {
	    			e.printStackTrace();
	    		}
	    	}
			return false;
	    	

	}

	

	/*protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}*/
	
	public static boolean silverbooked(HttpServletRequest request,String moviename,String showdate,String selectedSlot,String numericValue) throws ServletException, IOException {
		HttpSession ssnuser = request.getSession(false);
	    
	    DBHandler db = new DBHandler();
	   
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	        java.sql.Date showDate = null;

	        try {
	            if (showdate !=null && !showdate.isEmpty()) {
	                showDate = new java.sql.Date(sdf.parse(showdate).getTime());
	            }
	        } catch (ParseException e) {
	           
	            e.printStackTrace();
	            
	        }
	        
			List<java.sql.Date> showDates = (List<java.sql.Date>) ssnuser.getAttribute("showDatesList");
			if(showDates == null || showDates.isEmpty()) {
			showDates = List.of(showDate);
			}
	        
	    	Connection con =null;
	    	PreparedStatement tmt = null;
	    	ResultSet res =null;
	    	try{
	    		con =  db.getDBCon();
	    		 for (java.sql.Date date : showDates) {
	    			 
	    			 tmt = con.prepareStatement("select silverseatsbooked from tblseatsbooked where moviename=? and dateofshow=? and slotofshow=?");
	    			 tmt.setString(1,moviename);
	    			 tmt.setDate(2,date);
	    			 tmt.setString(3,selectedSlot);
	    			 res=tmt.executeQuery();
	    			 
	    			 while(res.next()){
	    				String silvernumbers= res.getString("silverseatsbooked");
		    			
		    			 if(silvernumbers !=null ) {
		    				 
		    				 String[] silverseatsarr =silvernumbers.split(",");
		    				
		    				 for(String ss:silverseatsarr) {
		    					 
		    					 if(ss.trim().equals(numericValue)) {
		    	    				 return true;
		    	    			 }
		    					 
		    				 }
		    			 }
		    			 
						 
					 }
	    			 
	    			
	    		 }
	    		 
	    	}catch(Exception e){
	    		e.printStackTrace();
	    	}finally {
	    		try {
	    			if(res!=null)res.close();
	    			if(tmt!=null)tmt.close();
	    			if(con!=null)con.close();
	    		}catch(Exception e) {
	    			e.printStackTrace();
	    		}
	    	}
			return false;
	    	

	}


}

