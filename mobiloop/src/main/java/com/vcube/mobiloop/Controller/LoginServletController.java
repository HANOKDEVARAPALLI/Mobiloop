
package com.vcube.mobiloop.Controller;

import java.io.IOException;

import com.vcube.mobiloop.dao.UserDAOImpl;
import com.vcube.mobiloop.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServletController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		UserDAOImpl dao = new UserDAOImpl();

		User user = dao.loginUser(email, password);

		if (user != null) {

			HttpSession session = request.getSession();
			session.setAttribute("loggedUser", user);

			response.sendRedirect("home.jsp");

		} else {

			response.sendRedirect("login.jsp");

		}
	}
}
