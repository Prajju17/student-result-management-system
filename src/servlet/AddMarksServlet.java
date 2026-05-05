package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import service.DBConnection;

@WebServlet("/addMarks")
public class AddMarksServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usn = request.getParameter("usn");
        String name = request.getParameter("name");
        int sem = Integer.parseInt(request.getParameter("sem"));

        int totalCredits = 0;
        int totalPoints = 0;

        try {
            Connection con = DBConnection.getConnection();

            for (int i = 1; i <= 5; i++) {

                String subject = request.getParameter("sub" + i);
                String mStr = request.getParameter("marks" + i);
                String cStr = request.getParameter("cred" + i);

                if (subject != null && !subject.isEmpty()) {

                    int marks = Integer.parseInt(mStr);
                    int credits = Integer.parseInt(cStr);

                    int gp;
                    if (marks >= 90) gp = 10;
                    else if (marks >= 80) gp = 9;
                    else if (marks >= 70) gp = 8;
                    else if (marks >= 60) gp = 7;
                    else if (marks >= 55) gp = 6;
                    else if (marks >= 50) gp = 5;
                    else if (marks >= 40) gp = 4;
                    else gp = 0;

                    totalCredits += credits;
                    totalPoints += gp * credits;

                    PreparedStatement ps = con.prepareStatement(
                    	    "INSERT INTO marks(usn, name, sem, subject, marks, credits) " +
                    	    "VALUES (?, ?, ?, ?, ?, ?) " +
                    	    "ON DUPLICATE KEY UPDATE " +
                    	    "marks = VALUES(marks), credits = VALUES(credits)");

                    ps.setString(1, usn);
                    ps.setString(2, name);
                    ps.setInt(3, sem);
                    ps.setString(4, subject);
                    ps.setInt(5, marks);
                    ps.setInt(6, credits);

                    ps.executeUpdate();
                }
            }

            double sgpa = (double) totalPoints / totalCredits;
            sgpa = Math.round(sgpa * 100.0) / 100.0;

         // Fetch current semester data
            PreparedStatement ps2 = con.prepareStatement(
                "SELECT * FROM marks WHERE usn=? AND sem=?"
            );
            ps2.setString(1, usn);
            ps2.setInt(2, sem);

            ResultSet rs = ps2.executeQuery();


            // CGPA calculation (all semesters)
            PreparedStatement ps3 = con.prepareStatement(
                "SELECT marks, credits FROM marks WHERE usn=?"
            );
            ps3.setString(1, usn);

            ResultSet rs2 = ps3.executeQuery();

            int totalC = 0;
            int totalP = 0;

            while(rs2.next()) {
                int m = rs2.getInt("marks");
                int c = rs2.getInt("credits");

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


            // Send data to JSP
            request.setAttribute("usn", usn);
            request.setAttribute("name", name);
            request.setAttribute("sem", sem);
            request.setAttribute("sgpa", sgpa);
            request.setAttribute("cgpa", cgpa);
            request.setAttribute("rs", rs);

            // Forward to result page
            request.getRequestDispatcher("WEB-INF/result.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}