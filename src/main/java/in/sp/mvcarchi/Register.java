package in.sp.mvcarchi;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import in.sp.connection.Dbconnnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/regisform")
public class Register extends HttpServlet {
   protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
	   
	   PrintWriter out = resp.getWriter(); 
	   
	   
	  String myname =  req.getParameter("name1");
	  String myemail =  req.getParameter("mail1");
	  String mypass =  req.getParameter("pass1");
	  String mycity =  req.getParameter("city1");
	  
	  
		  try {
			Connection con = Dbconnnection.getConnection();
			PreparedStatement ps = con.prepareStatement("INSERT INTO REGISTERTABLE VALUES (?,?,?,?)"); 
			ps.setString(1, myname);
			ps.setString(2, myemail);
			ps.setString(3, mypass);
			ps.setString(4, mycity);
			
			int count = ps.executeUpdate();
			
			if(count>0) {
				resp.setContentType("text/html");
				out.print("Registered Successfully!");
				RequestDispatcher rd = req.getRequestDispatcher("/login.html");
				rd.include(req, resp);
			}else {
				resp.setContentType("text/html");
				out.print("User not Registered!");
				RequestDispatcher rd = req.getRequestDispatcher("/register.html");
				rd.include(req, resp);
			}
			
		  } catch (Exception e) {
			
			e.printStackTrace();
		  }
	  
	  
	  

   }
}
