package servlet;

import java.io.*;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import service.DBConnection;

@WebServlet("/updateMarks")
public class UpdateMarksServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        int marks = Integer.parseInt(request.getParameter("marks"));
        int credits = Integer.parseInt(request.getParameter("credits"));

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE marks SET marks=?, credits=? WHERE id=?"
            );

            ps.setInt(1, marks);
            ps.setInt(2, credits);
            ps.setInt(3, id);

            ps.executeUpdate();

            String usn = request.getParameter("usn");
            int sem = Integer.parseInt(request.getParameter("sem"));

            response.sendRedirect("viewResult?usn=" + usn + "&sem=" + sem);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}