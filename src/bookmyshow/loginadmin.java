package bookmyshow;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/loginadmin")
public class loginadmin extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
	}

}
