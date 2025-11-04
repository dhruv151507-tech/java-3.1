
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class AttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String sid = req.getParameter("sid");
        String date = req.getParameter("date");
        String status = req.getParameter("status");

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");

            PreparedStatement pst = con.prepareStatement("INSERT INTO Attendance VALUES (?, ?, ?)");
            pst.setString(1, sid);
            pst.setString(2, date);
            pst.setString(3, status);
            pst.executeUpdate();

            out.println("<h3>Attendance Submitted Successfully!</h3>");
            con.close();
        }catch(Exception e){ out.println(e); }
    }
}
