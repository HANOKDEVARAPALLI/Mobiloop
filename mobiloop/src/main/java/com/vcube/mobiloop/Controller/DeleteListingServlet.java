package com.vcube.mobiloop.Controller;

import java.io.IOException;

import com.vcube.mobiloop.dao.MobileListingDAOImpl;
import com.vcube.mobiloop.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/deleteListing")
public class DeleteListingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loggedUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedUser");
        int userId = user.getUserId();

        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/myListings");
            return;
        }

        int listingId = Integer.parseInt(idParam);

        MobileListingDAOImpl dao = new MobileListingDAOImpl();
        boolean deleted = dao.deleteListing(listingId, userId);

        if (deleted) {
            response.sendRedirect(request.getContextPath() + "/myListings");
        } else {
            response.sendRedirect(request.getContextPath() + "/myListings");
        }
    }
}