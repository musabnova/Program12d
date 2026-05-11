package coom.myapp;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ch = request.getParameter("ch");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee",
                "root",
                "musab@123sql"
            );

            // 🔥 DELETE records starting with given character
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM Emp WHERE Emp_Name LIKE ?"
            );

            ps.setString(1, ch + "%");
            int rows = ps.executeUpdate();

            out.println("<h3>" + rows + " record(s) deleted</h3>");

            // 🔥 SHOW remaining records
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Emp");

            out.println("<h2>Salary Report</h2>");
            out.println("<hr>");

            while (rs.next()) {
                out.println("Emp_No : " + rs.getInt("Emp_NO") + "<br>");
                out.println("Emp_Name : " + rs.getString("Emp_Name") + "<br>");
                out.println("Basic : " + rs.getInt("Basicsalary") + "<br>");
                out.println("<hr>");
            }

            con.close();

        } catch (Exception e) {
            out.println("Error: " + e);
        }
    }
}