package com.vcube.mobiloop.Controller;

import java.io.IOException;
import java.util.List;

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

@WebServlet("/myListings")
public class MyListingsServlet extends HttpServlet {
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
		int userId = user.getUserId(); // ✅ make sure getter exists

		MobileListingDAOImpl dao = new MobileListingDAOImpl();
		List<MobileListing> myListings = dao.getListingsByUserId(userId);

		request.setAttribute("myListings", myListings);
		RequestDispatcher rd = request.getRequestDispatcher("myListings.jsp");
		rd.forward(request, response);
	}
}