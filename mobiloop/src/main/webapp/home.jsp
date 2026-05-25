<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="com.vcube.mobiloop.model.User" %>

<%
User user = (User) session.getAttribute("loggedUser");
if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Mobiloop Home</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
.carousel-item img{
    height:100%;
    object-fit:cover;
    filter:brightness(60%);
}

.carousel-caption{
    top:50%;
    transform:translateY(-50%);
}
</style>

</head>

<body>

<!-- ================= NAVBAR ================= -->

<nav class="navbar navbar-expand-lg navbar-dark bg-secondary">

<a class="navbar-brand"
href="<%=request.getContextPath()%>/viewMobiles">
<p class="text-danger">Mobiloop</p>
</a>

<button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav">
<span class="navbar-toggler-icon"></span>
</button>

<div class="collapse navbar-collapse" id="navbarNav">

<ul class="navbar-nav ml-auto">

<li class="nav-item">
<a class="nav-link text-warning">
Welcome, <%= user.getFullName() %>
</a>
</li>

<li class="nav-item">
<a class="nav-link text-success"
href="<%=request.getContextPath()%>/addMobile.jsp">
Post Mobile
</a>
</li>

<li class="nav-item">
<a class="nav-link text-primary"
href="<%=request.getContextPath()%>/viewMobiles">
View Mobiles
</a>
</li>

<li class="nav-item">
<a class="nav-link text-success"
href="<%=request.getContextPath()%>/myListings">
My Listings
</a>
</li>

<%
if("ADMIN".equals(user.getRole())){
%>
<li class="nav-item">
<a class="nav-link text-info"
href="<%=request.getContextPath()%>/adminListings">
Admin Panel
</a>
</li>
<%
}
%>

<li class="nav-item">
<a class="nav-link text-warning"
href="<%=request.getContextPath()%>/logout">
Logout
</a>
</li>

</ul>

</div>
</nav>

<!-- ================= CAROUSEL ================= -->

<div id="carouselExample" class="carousel slide" data-ride="carousel">

<div class="carousel-inner">

<div class="carousel-item active">
<img src="<%=request.getContextPath()%>/upload/mobile1.jpg" width=100% height=100%
class="d-block w-100">
<div class="carousel-caption">
<h3>Latest Smartphones</h3>
<p>Best Deals Available</p>
</div>
</div>

<div class="carousel-item">
<img src="<%=request.getContextPath()%>/upload/mobile2.jpg" width=100% height=100%
class="d-block w-100">
<div class="carousel-caption">
<h3>Buy & Sell Mobiles</h3>
<p>Easy & Fast</p>
</div>
</div>

<div class="carousel-item">
<img src="<%=request.getContextPath()%>/upload/mobile3.jpg" width=100% height=100%
class="d-block w-100">
<div class="carousel-caption">
<h3>Best Price Guaranteed</h3>
<p>Trusted Platform</p>
</div>
</div>

</div>

<a class="carousel-control-prev" href="#carouselExample" data-slide="prev">
<span class="carousel-control-prev-icon"></span>
</a>

<a class="carousel-control-next" href="#carouselExample" data-slide="next">
<span class="carousel-control-next-icon"></span>
</a>

</div>

<!-- ================= WELCOME ================= -->

<div class="text-center mt-4">
<h2 class="font-weight-bold text-primary">
Welcome to Mobiloop
</h2>

<p class="text-muted">
Buy & Sell Mobiles Easily
</p>
</div>

<!-- ================= JS ================= -->

<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>