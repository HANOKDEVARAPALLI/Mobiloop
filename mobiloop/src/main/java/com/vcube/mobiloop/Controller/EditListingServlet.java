package com.vcube.mobiloop.Controller;

import java.io.IOException;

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

@WebServlet("/editListing")
public class EditListingServlet extends HttpServlet {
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
        MobileListing listing = dao.getListingById(listingId, userId);

        if (listing == null) {
            response.sendRedirect(request.getContextPath() + "/myListings");
            return;
        }

        request.setAttribute("listing", listing);
        RequestDispatcher rd = request.getRequestDispatcher("/editMobile.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loggedUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedUser");
        int userId = user.getUserId();

        MobileListing listing = new MobileListing();
        listing.setListingId(Integer.parseInt(request.getParameter("listingId")));
        listing.setUserId(userId);
        listing.setBrandId(Integer.parseInt(request.getParameter("brandId")));
        listing.setCityId(Integer.parseInt(request.getParameter("cityId")));
        listing.setMobileName(request.getParameter("mobileName"));
        listing.setDescription(request.getParameter("description"));
        listing.setPrice(Double.parseDouble(request.getParameter("price")));
        listing.setPhoneCondition(request.getParameter("condition"));

        MobileListingDAOImpl dao = new MobileListingDAOImpl();
        boolean updated = dao.updateListing(listing);

        if (updated) {
            response.sendRedirect(request.getContextPath() + "/myListings");
        } else {
            response.sendRedirect(request.getContextPath() + "/editListing?id=" + listing.getListingId());
        }
    }
}