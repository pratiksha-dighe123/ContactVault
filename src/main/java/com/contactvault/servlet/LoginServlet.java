package com.contactvault.servlet;

import java.io.IOException;

import com.contactvault.dao.UserDAO;
import com.contactvault.db.DBConnection;
import com.contactvault.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");

        UserDAO dao =
                new UserDAO(DBConnection.getConnection());

        User user =
                dao.loginUser(email,password);

        if(user != null) {

            HttpSession session =
                    request.getSession();

            session.setAttribute("userObj", user);

            response.sendRedirect("dashboard.jsp");

        } else {

            response.getWriter()
            .println("Invalid Email or Password");

        }
    }
}