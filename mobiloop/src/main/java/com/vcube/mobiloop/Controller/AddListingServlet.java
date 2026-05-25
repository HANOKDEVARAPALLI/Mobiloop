package com.vcube.mobiloop.Controller;

import java.io.File;
import java.io.IOException;

import com.vcube.mobiloop.dao.MobileListingDAOImpl;
import com.vcube.mobiloop.model.MobileListing;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/addListing")
@MultipartConfig(
		fileSizeThreshold = 1024 * 1024 * 2,
		maxFileSize = 1024 * 1024 * 10,
		maxRequestSize = 1024 * 1024 * 50
)
public class AddListingServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			int userId = Integer.parseInt(request.getParameter("userId"));
			int brandId = Integer.parseInt(request.getParameter("brandId"));
			int cityId = Integer.parseInt(request.getParameter("cityId"));
			String mobileName = request.getParameter("mobileName");
			String description = request.getParameter("description");
			double price = Double.parseDouble(request.getParameter("price"));
			String phoneCondition = request.getParameter("phoneCondition");
			String listingType = request.getParameter("listingType");

			Part imagePart = request.getPart("mobileImage");

			String originalFileName = imagePart.getSubmittedFileName();

			if (originalFileName == null || originalFileName.isEmpty()) {
				response.sendRedirect("addMobile.jsp?msg=failed");
				return;
			}

			String fileName = System.currentTimeMillis() + "_" + originalFileName;

			String uploadPath = getServletContext().getRealPath("") + File.separator + "upload";
			File uploadDir = new File(uploadPath);

			if (!uploadDir.exists()) {
				uploadDir.mkdirs();
			}

			imagePart.write(uploadPath + File.separator + fileName);

			MobileListing m = new MobileListing();
			m.setUserId(userId);
			m.setBrandId(brandId);
			m.setCityId(cityId);
			m.setMobileName(mobileName);
			m.setDescription(description);
			m.setPrice(price);
			m.setPhoneCondition(phoneCondition);
			m.setStatus("PENDING");
			m.setListingType(listingType);

			MobileListingDAOImpl dao = new MobileListingDAOImpl();
			boolean result = dao.addMobileWithImage(m, fileName);

			if (result) {
				response.sendRedirect("addMobile.jsp?msg=success");
			} else {
				response.sendRedirect("addMobile.jsp?msg=failed");
			}

		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("addMobile.jsp?msg=failed");
		}
	}
}