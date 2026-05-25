package com.vcube.mobiloop.Controller;

import java.io.IOException;

import com.vcube.mobiloop.dao.UserDAOImpl;
import com.vcube.mobiloop.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServletController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		    String fullName = request.getParameter("fullName");
		    String email = request.getParameter("email");
		    String password = request.getParameter("password");
		    String phoneNumber = request.getParameter("phoneNumber");

		    //  SERVER SIDE VALIDATION
		    if(fullName == null || fullName.trim().isEmpty()){
		        response.sendRedirect("register.jsp");
		        return;
		    }

		    if(email == null || email.trim().isEmpty()){
		        response.sendRedirect("register.jsp");
		        return;
		    }

		    if(password ==null & password.trim().isEmpty()){
		        response.sendRedirect("register.jsp");
		        return;
		    }

		    if(phoneNumber == null || phoneNumber.length() != 10){
		        response.sendRedirect("register.jsp");
		        return;
		    }

		    //  Create User Object
		    User user = new User();
		    user.setFullName(fullName);
		    user.setEmail(email);
		    user.setPassword(password);
		    user.setPhoneNumber(phoneNumber);
		    user.setRole("USER");

		    //  Call DAO
		    UserDAOImpl dao = new UserDAOImpl();
		    boolean status = dao.registerUser(user);

		    if (status) {
		        response.sendRedirect("login.jsp");
		    } else {
		        response.sendRedirect("register.jsp");
		    }
	}
}