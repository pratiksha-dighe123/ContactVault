package com.contactvault.servlet;

import java.io.IOException;

import com.contactvault.dao.ContactDAO;
import com.contactvault.db.DBConnection;
import com.contactvault.entity.Contact;
import com.contactvault.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addContact")
public class AddContactServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession();

        User user =
                (User)session.getAttribute("userObj");

        int userId = user.getId();

        String name =
                request.getParameter("name");

        String phone =
                request.getParameter("phone");

        String altPhone =
                request.getParameter("altPhone");

        String email =
                request.getParameter("email");

        String address =
                request.getParameter("address");

        String category =
                request.getParameter("category");

        Contact c = new Contact(
                userId,
                name,
                phone,
                altPhone,
                email,
                address,
                category);

        ContactDAO dao =
                new ContactDAO(
                DBConnection.getConnection());

        boolean status =
                dao.addContact(c);

        if(status) {

            response.sendRedirect("dashboard.jsp");

        } else {

            response.getWriter()
            .println("Contact Not Added");

        }
    }
}