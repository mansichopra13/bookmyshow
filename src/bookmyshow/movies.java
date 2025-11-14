package bookmyshow;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeParseException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/movies")
public class movies extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
	
		try {
			SecurityCheck.adoSecCheck(request);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		HttpSession ssnadmin = request.getSession(false);
		 if(ssnadmin !=null)
			{
			
			out.println("session id / token          : "+ ssnadmin.getId());
			out.println("session last accessed time  : "+ ssnadmin.getLastAccessedTime());
			out.println("session is new              : "+ ssnadmin.isNew());
			}
		
	    String moviename = request.getParameter("moviename");
	    String star = request.getParameter("star");
	    String startdate = request.getParameter("startdate");
	    String enddate = request.getParameter("enddate");
	    
	    String slot912str = request.getParameter("slot912");
	    boolean slot912 = Boolean.parseBoolean(slot912str != null ? slot912str.trim().toLowerCase() : "false");
	    String slot912_db = String.valueOf(slot912);
	    
	    String slot1215str = request.getParameter("slot1215");
	    boolean slot1215 = Boolean.parseBoolean(slot1215str != null ? slot1215str.trim().toLowerCase() : "false");
	    String slot1215_db = String.valueOf(slot1215);
	    
	    String slot1518str = request.getParameter("slot1518");
	    boolean slot1518 = Boolean.parseBoolean(slot1518str != null ? slot1518str.trim().toLowerCase() : "false");
	    String slot1518_db = String.valueOf(slot1518);
	    
	    String slot1821str = request.getParameter("slot1821");
	    boolean slot1821 = Boolean.parseBoolean(slot1821str != null ? slot1821str.trim().toLowerCase() : "false");
	    String slot1821_db = String.valueOf(slot1821);
	    
	   
	    String gp = request.getParameter("gp");
	    String sp = request.getParameter("sp");
	    
	    String imagename = request.getParameter("imagename");
	    String language = request.getParameter("language");
	    
	    
	    String categoriesStr = request.getParameter("categories"); 
	    
	    try {
	       
	        /*DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	        LocalDate formattedStartDate = LocalDate.parse(startdate, formatter);
	        LocalDate formattedEndDate = LocalDate.parse(enddate, formatter);*/
	        
	        SimpleDateFormat usdf = new SimpleDateFormat("yyyy-MM-dd");
	        java.sql.Date startDate =new java.sql.Date(usdf.parse(startdate).getTime());
	        java.sql.Date endDate =new java.sql.Date(usdf.parse(enddate).getTime());

	      
	        Long goldprice = (gp != null && !gp.isEmpty()) ? Long.parseLong(gp) : 0L;
	        Long silverprice = (sp != null && !sp.isEmpty()) ? Long.parseLong(sp) : 0L;
	        ssnadmin.setAttribute("goldprice", goldprice);
		    ssnadmin.setAttribute("silverprice", silverprice);
	        
	        DBHandler db = new DBHandler();
	        db.insertTblmovies(request,response,moviename, star, startDate, endDate,
	        		slot912_db, slot1215_db, slot1518_db, slot1821_db,
	            goldprice, silverprice, imagename, language, categoriesStr);
			
	      	       
	        response.sendRedirect(request.getContextPath() + "/Admin/adminhomepage.jsp");

	    } catch (DateTimeParseException e) {
	    
	        e.printStackTrace();
	    } catch (NumberFormatException e) {
	    
	        e.printStackTrace();
	    } catch (Exception e) {
	       
	        e.printStackTrace();
	    }
	}

}
