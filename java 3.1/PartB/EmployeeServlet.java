
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class EmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        String id = req.getParameter("empid");

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");

            Statement st = con.createStatement();
            ResultSet rs;

            if(id != null && !id.isEmpty()) {
                rs = st.executeQuery("SELECT * FROM Employee WHERE EmpID=" + id);
            } else {
                rs = st.executeQuery("SELECT * FROM Employee");
            }

            out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Salary</th></tr>");
            while(rs.next()){
                out.println("<tr><td>"+rs.getInt(1)+"</td><td>"+rs.getString(2)+"</td><td>"+rs.getDouble(3)+"</td></tr>");
            }
            out.println("</table>");
            con.close();
        }catch(Exception e){ out.println(e); }
    }
}
