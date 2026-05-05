package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import service.DBConnection;

@WebServlet("/viewResult")
public class ViewResultServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usn = request.getParameter("usn");
        int sem = Integer.parseInt(request.getParameter("sem"));

        try {
            Connection con = DBConnection.getConnection();
            
            PreparedStatement psName = con.prepareStatement(
            	    "SELECT name FROM marks WHERE usn=? LIMIT 1"
            	);
            	psName.setString(1, usn);

            	ResultSet rsName = psName.executeQuery();

            	String name = "";
            	if(rsName.next()) {
            	    name = rsName.getString("name");
            	}

            // Fetch current semester data
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM marks WHERE usn=? AND sem=?"
            );
            ps.setString(1, usn);
            ps.setInt(2, sem);

            ResultSet rs = ps.executeQuery();

            // SGPA calculation (current sem)
            PreparedStatement psSGPA = con.prepareStatement(
                "SELECT marks, credits FROM marks WHERE usn=? AND sem=?"
            );
            psSGPA.setString(1, usn);
            psSGPA.setInt(2, sem);

            ResultSet rsSGPA = psSGPA.executeQuery();

            int totalCredits = 0;
            int totalPoints = 0;

            while(rsSGPA.next()) {
                int m = rsSGPA.getInt("marks");
                int c = rsSGPA.getInt("credits");

                int gp;
                if (m >= 90) gp = 10;
                else if (m >= 80) gp = 9;
                else if (m >= 70) gp = 8;
                else if (m >= 60) gp = 7;
                else if (m >= 55) gp = 6;
                else if (m >= 50) gp = 5;
                else if (m >= 40) gp = 4;
                else gp = 0;

                totalCredits += c;
                totalPoints += gp * c;
            }

            double sgpa = 0;
            if(totalCredits > 0) {
                sgpa = (double) totalPoints / totalCredits;
                sgpa = Math.round(sgpa * 100.0) / 100.0;
            }

            // CGPA calculation (all sems)
            PreparedStatement psCGPA = con.prepareStatement(
                "SELECT marks, credits FROM marks WHERE usn=?"
            );
            psCGPA.setString(1, usn);

            ResultSet rsCGPA = psCGPA.executeQuery();

            int totalC = 0;
            int totalP = 0;

            while(rsCGPA.next()) {
                int m = rsCGPA.getInt("marks");
                int c = rsCGPA.getInt("credits");

                int gp;
                if (m >= 90) gp = 10;
                else if (m >= 80) gp = 9;
                else if (m >= 70) gp = 8;
                else if (m >= 60) gp = 7;
                else if (m >= 55) gp = 6;
                else if (m >= 50) gp = 5;
                else if (m >= 40) gp = 4;
                else gp = 0;

                totalC += c;
                totalP += gp * c;
            }

            double cgpa = 0;
            if(totalC > 0) {
                cgpa = (double) totalP / totalC;
                cgpa = Math.round(cgpa * 100.0) / 100.0;
            }

            // Send to JSP
            request.setAttribute("rs", rs);
            request.setAttribute("usn", usn);
            request.setAttribute("name", name);
            request.setAttribute("sem", sem);
            request.setAttribute("sgpa", sgpa);
            request.setAttribute("cgpa", cgpa);

            request.getRequestDispatcher("WEB-INF/result.jsp")
                   .forward(request, response);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}