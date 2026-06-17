package controller;

import database.DBConnection;
import model.ProfileBean;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ProfileServlet")

public class ProfileServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String program = request.getParameter("program");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String intro = request.getParameter("intro");

        ProfileBean pb = new ProfileBean();

        pb.setName(name);
        pb.setStudentId(studentId);
        pb.setProgram(program);
        pb.setEmail(email);
        pb.setHobbies(hobbies);
        pb.setIntro(intro);

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                "INSERT INTO PROFILES (NAME, STUDENTID, PROGRAM, EMAIL, HOBBIES) VALUES (?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, pb.getName());
                ps.setString(2, pb.getStudentId());
                ps.setString(3, pb.getProgram());
                ps.setString(4, pb.getEmail());
                ps.setString(5, pb.getHobbies());

                int i = ps.executeUpdate();

                if(i > 0){
                System.out.println("Insert SUCCESS ✅");
                }

            
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        request.setAttribute("profile", pb);

        RequestDispatcher rd =
                request.getRequestDispatcher("profile.jsp");

        rd.forward(request, response);
    }
}