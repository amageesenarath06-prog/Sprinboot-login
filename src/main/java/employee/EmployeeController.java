package employee;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/employee")
public class EmployeeController extends HttpServlet {
	
	EmployeeDao empdao;
	
	public EmployeeController() {
		
		empdao = new EmployeeDao();
	}
	
	
	
	
	
	
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Get request working.....");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	//	System.out.println("Post request working.....");
		
		 
		           String fname  = request.getParameter("firstnameui");
		           System.out.println("fname  " +fname);
		
		           String lastnameui  = request.getParameter("lastnameui");
		           System.out.println("lastnameui " +lastnameui);
		
		           String emailui  = request.getParameter("emailui");
		           System.out.println("emailui  " +emailui);
		           
		           String nicui  = request.getParameter("nicui");
		           System.out.println("nicui  " +nicui);
		
		           String usernameui  = request.getParameter("usernameui");
		           System.out.println("usernameui  " +usernameui);
		
		           String passwordui = request.getParameter("passwordui");
		           System.out.println("passwordui " +passwordui);
		
		           String genderui= request.getParameter("genderui");
		           System.out.println("genderui " +genderui);
		           
		           String accountStatus ="DeActivated";
		           
		           
		          
		           
		            Employee   employeeObject  =  new Employee(fname,lastnameui,emailui,nicui,usernameui,passwordui,genderui,accountStatus);
		           
		            empdao.insertEmployee(employeeObject);
		            
		            
		           
		            System.out.println("First Name object "+ employeeObject.getFirstName());  
		           
		           
		           
		           
		           
		           
		
		
	}

}
