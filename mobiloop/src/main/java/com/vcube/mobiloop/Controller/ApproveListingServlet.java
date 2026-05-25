package com.vcube.mobiloop.Controller;

import java.io.IOException;

import com.vcube.mobiloop.dao.MobileListingDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/approveListing")
public class ApproveListingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String idParam = request.getParameter("listingId");
            System.out.println("Approve listingId = " + idParam);

            if (idParam == null || idParam.trim().isEmpty()) {
                response.sendRedirect("adminListings.jsp?msg=approvefailed");
                return;
            }

            int listingId = Integer.parseInt(idParam);

            MobileListingDAOImpl dao = new MobileListingDAOImpl();
            boolean result = dao.updateListingStatus(listingId, "APPROVED");

            if (result) {
                response.sendRedirect("adminListings.jsp?msg=approved");
            } else {
                response.sendRedirect("adminListings.jsp?msg=approvefailed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("adminListings.jsp?msg=approvefailed");
        }
    }
}