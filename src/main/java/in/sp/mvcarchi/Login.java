package in.sp.mvcarchi;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import in.sp.connection.Dbconnnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logform")
public class Login extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String myname = req.getParameter("mail1");
        String mypass = req.getParameter("pass1");

        try {
            Connection con = Dbconnnection.getConnection();

            if (con == null) {
                out.print("DB connection failed");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM REGISTERTABLE WHERE MAIL = ? AND PASSWORD = ?"
            );
            ps.setString(1, myname);
            ps.setString(2, mypass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("LOGIN SUCCESS");

                User user = new User();
                user.setName(rs.getString("name"));
                user.setMail(rs.getString("mail"));
                user.setCity(rs.getString("city"));

                HttpSession session = req.getSession();
                session.setAttribute("user_details", user);

                RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
                rd.forward(req, resp);
            } else {
                out.print("Login not successful");
                RequestDispatcher rd = req.getRequestDispatcher("/login.html");
                rd.include(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.print("ERROR OCCURRED");
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        resp.sendRedirect("login.html");
    }
}
