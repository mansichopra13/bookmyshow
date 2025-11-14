package bookmyshow;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;







public class SecurityCheck {
public static HttpSession udoSecCheck(HttpServletRequest request)throws Exception{
		
		HttpSession ssnuser = request.getSession(false);
		if(ssnuser == null) {
			throw new Exception("Invalid User, pls login first ");
		}
		return ssnuser;
	}

public static HttpSession adoSecCheck(HttpServletRequest request)throws Exception{
	
	HttpSession ssnadmin = request.getSession(false);
	if(ssnadmin == null) {
		throw new Exception("Invalid User, pls login first ");
	}
	return ssnadmin;
}
}
