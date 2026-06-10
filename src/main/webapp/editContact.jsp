<%@page import="com.contactvault.entity.Contact"%>
<%@page import="com.contactvault.dao.ContactDAO"%>
<%@page import="com.contactvault.db.DBConnection"%>
<%@ include file="navbar.jsp" %>

<%
int id=Integer.parseInt(request.getParameter("id"));

ContactDAO dao =
new ContactDAO(DBConnection.getConnection());

Contact c = dao.getContactById(id);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">
<title>Edit Contact</title>
</head>
<body>

<h2>Edit Contact</h2>

<form action="updateContact" method="post">

<input type="hidden"
name="id"
value="<%=c.getId()%>">

Name:
<input type="text"
name="name"
value="<%=c.getName()%>">

<br><br>

Phone:
<input type="text"
name="phone"
value="<%=c.getPhone()%>">

<br><br>

Alt Phone:
<input type="text"
name="altPhone"
value="<%=c.getAltPhone()%>">

<br><br>

Email:
<input type="email"
name="email"
value="<%=c.getEmail()%>">

<br><br>

Address:
<textarea name="address"><%=c.getAddress()%></textarea>

<br><br>

Category:

<select name="category">

<option value="Family">Family</option>
<option value="Friend">Friend</option>
<option value="Office">Office</option>
<option value="Client">Client</option>

</select>

<br><br>

<button type="submit">
Update Contact
</button>

</form>

</body>
</html>