
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Mobiloop - Login</title>

<!-- Bootstrap 4 CSS -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<!--  css link -->
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">

<!-- jQuery -->
<script src="https://cdn.jsdelivr.net/npm/jquery@3.7.1/dist/jquery.slim.min.js"></script>

<!-- Popper JS -->
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>

</head>


<body class="bg-light">

<div class="container-fluid">

<div class="row mt-5">

<div class="col-md-3"></div>

<div class="col-md-6">

<div class="card shadow">

<div class="card-header text-center bg-dark text-white">
<h3>Mobiloop Login</h3>
</div>

<div class="card-body">

<form action="login" method="post">

<div class="form-group">
<label>Email</label>
<input type="email" name="email" class="form-control" placeholder="Enter email" required>
</div>

<div class="form-group">
<label>Password</label>
<input type="password" name="password" class="form-control" placeholder="Enter password" required>
</div>

<div class="text-center">
<button type="submit" class="btn btn-primary btn-block">
Login
</button>
</div>

</form>

</div>

<div class="card-footer text-center">

Don't have an account ?
<a href="register.jsp">Register Here</a>

</div>

</div>

</div>

<div class="col-md-3"></div>

</div>

</div>

</body>

</html>
```
