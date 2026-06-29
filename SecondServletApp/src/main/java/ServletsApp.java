

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.jsp.JspWriter;



@jakarta.servlet.annotation.WebServlet("/ServletsApp")
public class ServletsApp extends jakarta.servlet.http.HttpServlet {

   
    public ServletsApp() {
       
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("username");
		String city=request.getParameter("usercity");
		PrintWriter writer =response.getWriter();
		writer.println("Hello "+name);
		writer.println("i know your from "+city);
		
		
	}

}
