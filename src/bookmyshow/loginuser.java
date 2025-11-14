
package bookmyshow;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bookmyshow.DBHandler;


@WebServlet("/loginuser")
public class loginuser extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	
    	
        String strEmail = request.getParameter("em");
        String strPwd = request.getParameter("pass");
        
        DBHandler db = new DBHandler();
        boolean result = db.isValidUser(strEmail, strPwd);
        
        if(result == true){
        	 Connection con = null;
             PreparedStatement stmt = null;
             ResultSet rs = null;
             
            try {
            	con = db.getDBCon();
                stmt = con.prepareStatement("select FIRSTNAME, LASTNAME, EMAIL, CONTACT from showuser where EMAIL = ?");
                stmt.setString(1, strEmail);
                rs = stmt.executeQuery();
                
                if (rs.next()) {
                    String firstName = rs.getString("FIRSTNAME");
                    String lastName = rs.getString("LASTNAME");
                    String fullname = firstName + " " + lastName;
                    String email = rs.getString("EMAIL");
                    long contact = rs.getLong("CONTACT");
                    
                   
                    HttpSession ssnuser = request.getSession(true); 
                    ssnuser.setAttribute("fullname", fullname);
                    ssnuser.setAttribute("contact", contact);
                    ssnuser.setAttribute("em", email);
                    
               
                    
                    response.sendRedirect(request.getContextPath() + "/User/userhomepage.jsp");
                }else {
                    response.sendRedirect(request.getContextPath() + "/err");
                }
                
                rs.close();
                stmt.close();
                con.close();
            }
            
            catch(SQLException e) {
                e.printStackTrace();
                response.sendRedirect(request.getContextPath() + "/err");
            } 
                 
        }
        else {
            response.sendRedirect(request.getContextPath() + "/err");
        }
        
    }
    
}




//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		String strEmail = request.getParameter("em");
//		String strPwd =	request.getParameter("pass");
//		
//		DBHandler db = new DBHandler();
//		boolean result = db.isValidUser(strEmail , strPwd);
//		
//		if(result==true){
//			HttpSession ssnuser = request.getSession();
//			ssnuser.setAttribute("em",strEmail);
//			
//			response.sendRedirect(request.getContextPath() + "/User/userhomepage.jsp");
//		}
//		else{
//			response.sendRedirect(request.getContextPath()+ "/err");
//			//request.setAttribute("error", "Login failed");
//	       // request.getRequestDispatcher("userlogin.jsp").forward(request, response);
//		}
//	}


/*  ssnuser.setAttribute("firstname", firstName);
  ssnuser.setAttribute("lastname", lastName);*/




