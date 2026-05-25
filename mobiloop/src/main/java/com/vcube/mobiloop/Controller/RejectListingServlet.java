package com.vcube.mobiloop.Controller;

import java.io.IOException;

import com.vcube.mobiloop.dao.MobileListingDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/rejectListing")
public class RejectListingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String idParam = request.getParameter("listingId");
            System.out.println("Reject listingId = " + idParam);

            if (idParam == null || idParam.trim().isEmpty()) {
                response.sendRedirect("adminListings.jsp?msg=failed");
                return;
            }

            int listingId = Integer.parseInt(idParam);

            MobileListingDAOImpl dao = new MobileListingDAOImpl();
            boolean result = dao.rejectListing(listingId);

            if (result) {
                response.sendRedirect("adminListings.jsp?msg=rejected");
            } else {
                response.sendRedirect("adminListings.jsp?msg=failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("adminListings.jsp?msg=failed");
        }
    }
}