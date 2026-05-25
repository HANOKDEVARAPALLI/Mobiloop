<%@ page import="com.vcube.mobiloop.model.MobileListing" %>

<%
MobileListing m = (MobileListing) request.getAttribute("mobile");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Mobile Details</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
    body{
        background-color:#f8f9fa;
    }

    .mobile-img{
        width:100%;
        max-width:350px;
        height:300px;
        object-fit:cover;
        border-radius:10px;
        border:1px solid #ddd;
    }

    .details-card{
        border-radius:10px;
        box-shadow:0 2px 10px rgba(0,0,0,0.1);
    }
</style>

</head>

<body>

<div class="container mt-5">

    <div class="card details-card p-4">

        <div class="row">

            <!-- IMAGE SECTION -->
            <div class="col-md-4 text-center">

                <%
                if(m != null && m.getImagePath() != null && !m.getImagePath().isEmpty()){
                %>
                    <img src="<%=request.getContextPath()%>/upload/<%=m.getImagePath()%>" 
                         class="mobile-img mb-3" alt="Mobile Image">
                <%
                } else {
                %>
                    <img src="https://via.placeholder.com/350x300?text=No+Image"
                         class="mobile-img mb-3" alt="No Image">
                <%
                }
                %>

            </div>

            <!-- DETAILS SECTION -->
            <div class="col-md-8">

                <h2 class="mb-3"><%= m != null ? m.getMobileName() : "N/A" %></h2>

                <p><%= m != null ? m.getDescription() : "" %></p>

                <p><b>Brand:</b> <%= m != null && m.getBrandName()!=null ? m.getBrandName() : "N/A" %></p>

                <p><b>City:</b> <%= m != null && m.getCityName()!=null ? m.getCityName() : "N/A" %></p>

                <p><b>Type:</b> <%= m != null ? m.getListingType() : "N/A" %></p>

                <h4 class="text-success">₹ <%= m != null ? m.getPrice() : "0" %></h4>

                <p><b>Condition:</b> <%= m != null ? m.getPhoneCondition() : "N/A" %></p>

                <a href="viewMobiles" class="btn btn-primary mt-3">
                    ← Back to Listings
                </a>

            </div>

        </div>

    </div>

</div>

</body>
</html>