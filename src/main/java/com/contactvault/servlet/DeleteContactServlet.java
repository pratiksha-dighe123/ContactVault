package com.contactvault.servlet;

import java.io.IOException;

import com.contactvault.dao.ContactDAO;
import com.contactvault.db.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteContact")
public class DeleteContactServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                request.getParameter("id"));

        ContactDAO dao =
                new ContactDAO(
                DBConnection.getConnection());

        boolean status =
                dao.deleteContact(id);

        response.sendRedirect("viewContacts.jsp");
    }
}