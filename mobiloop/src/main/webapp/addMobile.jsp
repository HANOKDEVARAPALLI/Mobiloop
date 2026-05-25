<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.vcube.mobiloop.model.User"%>

<%
User user = (User) session.getAttribute("loggedUser");
if (user == null) {
	response.sendRedirect("login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Mobile</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

</head>
<body style="background-color: #f8f9fa;">

	<div class="container mt-5">
		<div class="row justify-content-center">
			<div class="col-md-8">

				<div class="card shadow">
					<div class="card-body">
						<h3 class="text-center mb-4">Post Mobile</h3>

						<%
						String msg = request.getParameter("msg");
						if ("success".equals(msg)) {
						%>
						<div class="alert alert-success text-center">
							Mobile added successfully
						</div>
						<%
						} else if ("failed".equals(msg)) {
						%>
						<div class="alert alert-danger text-center">
							Failed to add mobile
						</div>
						<%
						}
						%>

						<form action="addListing" method="post" enctype="multipart/form-data">

							<input type="hidden" name="userId" value="<%=user.getUserId()%>">

							<div class="form-group">
								<label>Brand</label>
								<select name="brandId" class="form-control" required>
									<option value="">-- Select Brand --</option>
									<option value="1">Samsung</option>
									<option value="2">Apple</option>
									<option value="3">OnePlus</option>
									<option value="4">Vivo</option>
								</select>
							</div>

							<div class="form-group">
								<label>Mobile Name</label>
								<input type="text" name="mobileName" class="form-control" required>
							</div>

							<div class="form-group">
								<label>Price</label>
								<input type="number" step="0.01" name="price" class="form-control" required>
							</div>

							<div class="form-group">
								<label>Description</label>
								<textarea name="description" class="form-control" rows="4" required></textarea>
							</div>

							<div class="form-group">
								<label>Phone Condition</label>
								<select name="phoneCondition" class="form-control" required>
									<option value="">-- Select Condition --</option>
									<option value="Excellent">Excellent</option>
									<option value="Good">Good</option>
									<option value="Average">Average</option>
								</select>
							</div>

							<div class="form-group">
								<label>Listing Type</label>
								<select name="listingType" class="form-control" required>
									<option value="">-- Select Listing Type --</option>
									<option value="SELL">Sell</option>
									<option value="BUY">Buy</option>
									<option value="EXCHANGE">Exchange</option>
								</select>
							</div>

							<div class="form-group">
								<label>City</label>
								<select name="cityId" class="form-control" required>
									<option value="">-- Select City --</option>
									<option value="1">Hyderabad</option>
									<option value="2">Bangalore</option>
									<option value="3">Chennai</option>
								</select>
							</div>

							<div class="form-group">
								<label>Upload Image</label>
								  <input type="file" name="mobileImage" class="form-control-file" accept="image/*" required>
							</div>

							<div class="text-center">
								<button type="submit" class="btn btn-primary">Post Mobile</button>
							</div>

						</form>

					</div>
				</div>

			</div>
		</div>
	</div>

</body>
</html>