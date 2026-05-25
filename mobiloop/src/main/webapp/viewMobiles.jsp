<%@ page import="java.util.*,com.vcube.mobiloop.model.MobileListing" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Mobiles</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
body{
    background:#f8f9fa;
}

.mobile-img{
    width:100%;
    height:220px;
    object-fit:cover;
}
</style>

</head>

<body>

<div class="container mt-4">
<h3 class="text-center mb-4">Available Mobiles</h3>

<div class="row">

<%
List<MobileListing> list =
    (List<MobileListing>) request.getAttribute("mobileList");

if(list != null && !list.isEmpty()){
    for(MobileListing m : list){
%>

<div class="col-md-4 mt-3">
    <div class="card h-100 shadow-sm">

        <%
        if(m.getImagePath() != null && !m.getImagePath().isEmpty()){
        %>
            <img src="<%=request.getContextPath()%>/upload/<%=m.getImagePath()%>"
                 class="card-img-top mobile-img">
        <%
        } else {
        %>
            <img src="https://via.placeholder.com/300x220?text=No+Image"
                 class="card-img-top mobile-img">
        <%
        }
        %>

        <div class="card-body">

            <h5><%=m.getMobileName()%></h5>

            <p><%=m.getDescription()%></p>

            <p><b>Brand:</b> <%=m.getBrandName()%></p>
            <p><b>City:</b> <%=m.getCityName()%></p>

            <h6 class="text-success">₹ <%=m.getPrice()%></h6>

            <a href="mobileDetails?listingId=<%=m.getListingId()%>"
               class="btn btn-primary btn-sm">
                View Details
            </a>

        </div>

    </div>
</div>

<%
    }
} else {
%>

<div class="col-12">
<div class="alert alert-info text-center">
No mobiles available
</div>
</div>

<%
}
%>

</div>
</div>

<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>