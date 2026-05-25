package com.vcube.mobiloop.Controller;

import java.io.IOException;
import java.util.List;

import com.vcube.mobiloop.dao.MobileListingDAOImpl;
import com.vcube.mobiloop.model.MobileListing;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/viewMobiles")
public class ViewMobilesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        MobileListingDAOImpl dao = new MobileListingDAOImpl();

        List<MobileListing> list = dao.getAllListings();

        request.setAttribute("mobileList", list);

        request.getRequestDispatcher("viewMobiles.jsp").forward(request, response);
    }
}