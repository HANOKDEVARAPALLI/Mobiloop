package com.vcube.mobiloop.Controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.vcube.mobiloop.dao.MobileListingDAOImpl;
import com.vcube.mobiloop.model.MobileListing;
import com.vcube.mobiloop.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminListings")
public class AdminListingsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loggedUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedUser");

        // ROLE CHECK
        if (!"ADMIN".equals(user.getRole())) {
            response.sendRedirect("home.jsp");
            return;
        }

        MobileListingDAOImpl dao = new MobileListingDAOImpl();

        List<MobileListing> list = dao.getAllListingsForAdmin();

        request.setAttribute("allListings", list);Map<String, List<String>> userMobileDetails = dao.getUserMobileDetails();

request.setAttribute("userMobileDetails", userMobileDetails);
        

        RequestDispatcher rd = request.getRequestDispatcher("adminListings.jsp");
        rd.forward(request, response);
    }
}