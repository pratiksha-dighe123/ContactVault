<%@ page import="com.contactvault.entity.User"%>

<%
User user=(User)session.getAttribute("userObj");

if(user==null){
	response.sendRedirect("login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">
<title>Add Contact</title>

<style>

body{
	font-family:Arial;
	background:#f4f4f4;
}

.container{
	width:500px;
	margin:auto;
	margin-top:30px;
	background:white;
	padding:20px;
	box-shadow:0px 0px 10px gray;
	border-radius:10px;
}

input,textarea,select{
	width:100%;
	padding:10px;
	margin-top:10px;
}

button{
	width:100%;
	padding:10px;
	background:blue;
	color:white;
	border:none;
	margin-top:10px;
}

</style>

</head>
<body>

<div class="container">

<h2>Add New Contact</h2>

<form action="addContact" method="post">

<input type="text" name="name" placeholder="Contact Name" required>

<input type="text" name="phone" placeholder="Phone Number" required>

<input type="text" name="altPhone" placeholder="Alternative Phone">

<input type="email" name="email" placeholder="Email">

<textarea name="address" placeholder="Address"></textarea>

<select name="category">

<option>Family</option>
<option>Friend</option>
<option>Office</option>
<option>Client</option>

</select>

<button>Add Contact</button>

</form>

</div>

</body>
</html>