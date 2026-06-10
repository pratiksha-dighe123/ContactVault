package com.contactvault.servlet;

import java.io.IOException;

import com.contactvault.dao.ContactDAO;
import com.contactvault.db.DBConnection;
import com.contactvault.entity.Contact;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/updateContact")
public class UpdateContactServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                request.getParameter("id"));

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

        Contact c = new Contact();

        c.setId(id);
        c.setName(name);
        c.setPhone(phone);
        c.setAltPhone(altPhone);
        c.setEmail(email);
        c.setAddress(address);
        c.setCategory(category);

        ContactDAO dao =
                new ContactDAO(
                DBConnection.getConnection());

        dao.updateContact(c);

        response.sendRedirect("viewContacts.jsp");
    }
}