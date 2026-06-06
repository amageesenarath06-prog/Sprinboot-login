package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

	private static String jdbcurl="jdbc:mysql://localhost:3306/projectdb1?useSSL=false";
	private static String jdbcusername="root";
	private static String jdbcpassword="";
	private static String jdbcdriver="com.mysql.cj.jdbc.Driver";
	
	  public static Connection getDatabaseConnection(){
		  
		  Connection connection = null;
		  
		  try {
		  
		      Class.forName(jdbcdriver);
		                              
		  connection  = DriverManager.getConnection(jdbcurl,jdbcusername,jdbcpassword);
		  
	  }catch(SQLException ex){
		  ex.printStackTrace();
	  }  
		  
	   catch(ClassNotFoundException ex1){
		  ex1.printStackTrace();  
	   }    
		  
		   return connection;
		   
	  }
	
	
}
