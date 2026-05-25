<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, java.util.Map" %>
<%@ page import="com.vcube.mobiloop.model.MobileListing" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Mobile Listings</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
    body{
        background-color:#f8f9fa;
    }

    .page-title{
        text-align:center;
        margin:40px 0 30px;
        font-weight:700;
        color:#1f2d3d;
    }

    .table-container{
        background:#fff;
        padding:25px;
        border-radius:10px;
        box-shadow:0 2px 10px rgba(0,0,0,0.08);
    }

    .mobile-img{
        width:90px;
        height:90px;
        object-fit:cover;
        border-radius:8px;
        border:1px solid #ddd;
    }
</style>

</head>
<body>

<div class="container mt-4">
    <h1 class="page-title">Admin Mobile Listings</h1>

    <%
    String msg = request.getParameter("msg");
    if("approved".equals(msg)){
    %>
        <div class="alert alert-success text-center">Listing approved successfully</div>
    <%
    } else if("approvefailed".equals(msg)){
    %>
        <div class="alert alert-danger text-center">Failed to approve listing</div>
    <%
    } else if("rejected".equals(msg)){
    %>
        <div class="alert alert-warning text-center">Listing rejected successfully</div>
    <%
    }
    %>

    <!-- MOBILE TABLE -->
    <div class="table-container">
        <table class="table table-bordered table-hover">
            <thead class="thead-dark">
                <tr>
                    <th>ID</th>
                    <th>Image</th>
                    <th>Name</th>
                    <th>Brand</th>
                    <th>City</th>
                    <th>Price</th>
                    <th>Status</th>
                </tr>
            </thead>

            <tbody>
            <%
            List<MobileListing> list =
                (List<MobileListing>) request.getAttribute("allListings");

            if(list != null){
                for(MobileListing m : list){
            %>
                <tr>
                    <td><%=m.getListingId()%></td>

                    <td>
                        <img src="<%=request.getContextPath()%>/upload/<%=m.getImagePath()%>"
                             class="mobile-img">
                    </td>

                    <td><%=m.getMobileName()%></td>
                    <td><%=m.getBrandName()%></td>
                    <td><%=m.getCityName()%></td>
                    <td>₹ <%=m.getPrice()%></td>
                    <td><%=m.getStatus()%></td>
                </tr>
            <%
                }
            }
            %>
            </tbody>
        </table>
    </div>

    <!-- USER DETAILS TABLE -->
    <h3 class="text-center mt-5">User Mobile Details</h3>

    <table class="table table-bordered mt-3">
        <thead class="thead-dark">
            <tr>
                <th>User</th>
                <th>Mobiles</th>
                <th>Total</th>
            </tr>
        </thead>

        <tbody>
        <%
        Map<String, List<String>> details =
            (Map<String, List<String>>) request.getAttribute("userMobileDetails");

        if(details != null){
            for(Map.Entry<String, List<String>> entry : details.entrySet()){
        %>
            <tr>
                <td><%=entry.getKey()%></td>

                <td>
                    <%
                    for(String mobile : entry.getValue()){
                    %>
                        <span class="badge badge-info"><%=mobile%></span>
                    <%
                    }
                    %>
                </td>

                <td><%=entry.getValue().size()%></td>
            </tr>
        <%
            }
        }
        %>
        </tbody>
    </table>

    <!-- CHART -->
    <h3 class="text-center mt-5">User Mobile Chart</h3>
    <canvas id="userChart"></canvas>

</div>

<!-- CHART JS -->
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

<script>
    var labels = [];
    var data = [];

    <%
    if(details != null){
        for(Map.Entry<String, List<String>> entry : details.entrySet()){
    %>
        labels.push("<%=entry.getKey()%>");
        data.push(<%=entry.getValue().size()%>);
    <%
        }
    }
    %>

    var ctx = document.getElementById('userChart').getContext('2d');

    new Chart(ctx, {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [{
                label: 'Mobiles Posted',
                data: data,
                backgroundColor: 'rgba(54, 162, 235, 0.6)'
            }]
        }
    });
</script>

</body>
</html>