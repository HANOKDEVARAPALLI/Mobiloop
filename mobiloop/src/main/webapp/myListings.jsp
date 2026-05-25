<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.vcube.mobiloop.model.MobileListing"%>

<%
List<MobileListing> myListings = (List<MobileListing>) request.getAttribute("myListings");
if (myListings == null)
	myListings = new ArrayList<>();
%>

<!DOCTYPE html>
<html>
<head>
<title>My Listings</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<!--  css link -->
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>

	<div class="container mt-4">
		<h3 class="text-center mb-4">My Listings</h3>

		<%
		if (myListings.isEmpty()) {
		%>
		<div class="alert alert-info text-center">You have not posted
			any listings yet.</div>
		<%
		} else {
		%>

		<div class="table-responsive">
			<table class="table table-bordered table-hover">
				<thead class="thead-dark">
					<tr>
						<th>Listing ID</th>
						<th>Mobile Name</th>
						<th>Description</th>
						<th>Price</th>
						<th>Condition</th>
						<th>Status</th>
						<th>Actions</th>
						<th>Type</th>
					</tr>
				</thead>

				<tbody>
					<%
					for (MobileListing m : myListings) {
					%>
					<tr>
						<td><%=m.getListingId()%></td>
						<td><%=m.getMobileName()%></td>
						<td><%=m.getDescription()%></td>
						<td>₹ <%=m.getPrice()%></td>
						<td><%=m.getPhoneCondition()%></td>
						<td><%=m.getListingType()%></td>
						<td><%=(m.getStatus() == null ? "-" : m.getStatus())%></td>
						<td><a class="btn btn-sm btn-primary"
							href="<%=request.getContextPath()%>/editListing?id=<%=m.getListingId()%>">
								Edit </a> <a class="btn btn-sm btn-danger"
							href="<%=request.getContextPath()%>/deleteListing?id=<%=m.getListingId()%>"
							onclick="return confirm('Are you sure you want to delete this listing?');">
								Delete </a></td>
					</tr>
					<%
					}
					%>
				</tbody>
			</table>
		</div>

		<%
		}
		%>
	</div>

</body>
</html>