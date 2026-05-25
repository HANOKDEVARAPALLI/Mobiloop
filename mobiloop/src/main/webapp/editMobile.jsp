<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.vcube.mobiloop.model.MobileListing" %>
<%@ page import="com.vcube.mobiloop.model.User" %>

<%
User user = (User) session.getAttribute("loggedUser");
if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

MobileListing listing = (MobileListing) request.getAttribute("listing");
if(listing == null){
    response.sendRedirect(request.getContextPath() + "/myListings");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Mobile</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>

<div class="container mt-5">
    <div class="container-box">
        <h3 class="text-center page-title">Edit Mobile Listing</h3>

        <form action="<%=request.getContextPath()%>/editListing" method="post">

            <input type="hidden" name="listingId" value="<%=listing.getListingId()%>">

            <div class="form-group">
                <label>Brand</label>
                <select name="brandId" class="form-control" required>
                    <option value="1" <%= listing.getBrandId()==1 ? "selected" : "" %>>Samsung</option>
                    <option value="2" <%= listing.getBrandId()==2 ? "selected" : "" %>>Apple</option>
                    <option value="3" <%= listing.getBrandId()==3 ? "selected" : "" %>>OnePlus</option>
                    <option value="4" <%= listing.getBrandId()==4 ? "selected" : "" %>>Vivo</option>
                </select>
            </div>

            <div class="form-group">
                <label>City</label>
                <select name="cityId" class="form-control" required>
                    <option value="1" <%= listing.getCityId()==1 ? "selected" : "" %>>Hyderabad</option>
                    <option value="2" <%= listing.getCityId()==2 ? "selected" : "" %>>Chennai</option>
                    <option value="3" <%= listing.getCityId()==3 ? "selected" : "" %>>Bangalore</option>
                    <option value="4" <%= listing.getCityId()==4 ? "selected" : "" %>>Delhi</option>
                </select>
            </div>

            <div class="form-group">
                <label>Mobile Name</label>
                <input type="text" name="mobileName" class="form-control"
                       value="<%=listing.getMobileName()%>" required>
            </div>

            <div class="form-group">
                <label>Description</label>
                <textarea name="description" class="form-control" rows="4"><%=listing.getDescription()%></textarea>
            </div>

            <div class="form-group">
                <label>Price</label>
                <input type="number" step="0.01" name="price" class="form-control"
                       value="<%=listing.getPrice()%>" required>
            </div>

            <div class="form-group">
                <label>Condition</label>
                <select name="condition" class="form-control" required>
                    <option value="EXCELLENT" <%= "EXCELLENT".equals(listing.getPhoneCondition()) ? "selected" : "" %>>EXCELLENT</option>
                    <option value="GOOD" <%= "GOOD".equals(listing.getPhoneCondition()) ? "selected" : "" %>>GOOD</option>
                    <option value="FAIR" <%= "FAIR".equals(listing.getPhoneCondition()) ? "selected" : "" %>>FAIR</option>
                </select>
            </div>

            <button type="submit" class="btn btn-primary">Update Listing</button>
            <a href="<%=request.getContextPath()%>/myListings" class="btn btn-secondary">Cancel</a>

        </form>
    </div>
</div>

</body>
</html>