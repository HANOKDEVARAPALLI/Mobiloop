package com.vcube.mobiloop.Controller;

import java.io.IOException;

import com.vcube.mobiloop.dao.MobileListingDAOImpl;
import com.vcube.mobiloop.model.MobileListing;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/mobileDetails")
public class MobileDetailsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int listingId = Integer.parseInt(request.getParameter("listingId"));

            MobileListingDAOImpl dao = new MobileListingDAOImpl();
            MobileListing mobile = dao.getListingById(listingId);

            request.setAttribute("mobile", mobile);

            request.getRequestDispatcher("mobileDetails.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewMobiles.jsp");
        }
    }
}