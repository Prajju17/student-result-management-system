package servlet;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.StudentResult;
import service.DBConnection;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int sem = Integer.parseInt(request.getParameter("sem"));

        try {
            Connection con = DBConnection.getConnection();

            // get distinct students
            PreparedStatement ps = con.prepareStatement(
                "SELECT DISTINCT usn, name FROM marks WHERE sem=? ORDER BY usn"
            );
            ps.setInt(1, sem);

            ResultSet rs = ps.executeQuery();

            List<StudentResult> list = new ArrayList<>();

            while(rs.next()) {

                String usn = rs.getString("usn");
                String name = rs.getString("name");

                StudentResult s = new StudentResult();
                s.setUsn(usn);
                s.setName(name);

                // -------- SGPA (current sem) --------
                PreparedStatement ps1 = con.prepareStatement(
                    "SELECT marks, credits FROM marks WHERE usn=? AND sem=?"
                );
                ps1.setString(1, usn);
                ps1.setInt(2, sem);

                ResultSet rs1 = ps1.executeQuery();

                int tc = 0, tp = 0;

                while(rs1.next()) {
                    int m = rs1.getInt("marks");
                    int c = rs1.getInt("credits");

                    int gp = (m >= 90) ? 10 :
                             (m >= 80) ? 9 :
                             (m >= 70) ? 8 :
                             (m >= 60) ? 7 :
                             (m >= 55) ? 6 :
                             (m >= 50) ? 5 :
                             (m >= 40) ? 4 : 0;

                    tc += c;
                    tp += gp * c;
                }

                double sgpa = (tc > 0) ? (double) tp / tc : 0;
                sgpa = Math.round(sgpa * 100.0) / 100.0;
                s.setSgpa(sgpa);

                // -------- CGPA (all sems) --------
                PreparedStatement ps2 = con.prepareStatement(
                    "SELECT marks, credits FROM marks WHERE usn=?"
                );
                ps2.setString(1, usn);

                ResultSet rs2 = ps2.executeQuery();

                int tc2 = 0, tp2 = 0;

                while(rs2.next()) {
                    int m = rs2.getInt("marks");
                    int c = rs2.getInt("credits");

                    int gp = (m >= 90) ? 10 :
                             (m >= 80) ? 9 :
                             (m >= 70) ? 8 :
                             (m >= 60) ? 7 :
                             (m >= 55) ? 6 :
                             (m >= 50) ? 5 :
                             (m >= 40) ? 4 : 0;

                    tc2 += c;
                    tp2 += gp * c;
                }

                double cgpa = (tc2 > 0) ? (double) tp2 / tc2 : 0;
                cgpa = Math.round(cgpa * 100.0) / 100.0;
                s.setCgpa(cgpa);

                list.add(s);
            }

            request.setAttribute("list", list);
            request.setAttribute("sem", sem);

            request.getRequestDispatcher("WEB-INF/studentList.jsp")
                   .forward(request, response);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}