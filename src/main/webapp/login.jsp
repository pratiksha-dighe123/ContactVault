<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">
<title>Login</title>

<style>

body{
	font-family:Arial;
	background:#f4f4f4;
}

.container{
	width:400px;
	margin:50px auto;
	background:white;
	padding:20px;
	border-radius:10px;
	box-shadow:0px 0px 10px gray;
}

input{
	width:100%;
	padding:10px;
	margin:8px 0;
}

button{
	width:100%;
	padding:10px;
	background:green;
	color:white;
	border:none;
}

</style>

</head>
<body>

<div class="container">

<h2 align="center">User Login</h2>

<form action="login" method="post">

<input type="email"
name="email"
placeholder="Enter Email"
required>

<input type="password"
name="password"
placeholder="Enter Password"
required>

<button type="submit">Login</button>

</form>

</div>

</body>
</html>