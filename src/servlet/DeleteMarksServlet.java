package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import service.DBConnection;

@WebServlet("/deleteMarks")
public class DeleteMarksServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String usn = request.getParameter("usn");
        int sem = Integer.parseInt(request.getParameter("sem"));

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM marks WHERE id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();

            // redirect back to same result page
            response.sendRedirect("viewResult?usn=" + usn + "&sem=" + sem);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}