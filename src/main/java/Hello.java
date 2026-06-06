

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/hello")
public class Hello extends HttpServlet {
	

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
		response.setContentType("text/html");
		
		PrintWriter pw =response.getWriter();
		  
		
		pw.println("<html><head></head><body>");
		pw.println("<h2> Hi Hello </h2>");  
		pw.println("</body></html>"); 
		
		pw.close();  
		  
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
        response.setContentType("text/html");
		
		PrintWriter pw =response.getWriter();
		  
		
		pw.println("<html><head></head><body>");
		pw.println("<h2> Post Request working </h2>");  
		pw.println("</body></html>"); 
		
		pw.close(); 
		
		
		
		
		
		
		
		
		
		
	}

}  