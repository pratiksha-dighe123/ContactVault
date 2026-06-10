<%@page import="java.util.*"%>
<%@page import="com.contactvault.entity.*"%>
<%@page import="com.contactvault.dao.*"%>
<%@page import="com.contactvault.db.DBConnection"%>
<%@ include file="navbar.jsp" %>

<%
User user=(User)session.getAttribute("userObj");

if(user==null){
    response.sendRedirect("login.jsp");
    return;
}

String keyword=request.getParameter("keyword");

ContactDAO dao =
new ContactDAO(DBConnection.getConnection());

List<Contact> list =
dao.searchContacts(user.getId(), keyword);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<title>Search Results</title>
</head>
<body>

<h2>Search Results</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Name</th>
<th>Phone</th>
<th>Email</th>
<th>Category</th>
</tr>

<%
for(Contact c:list){
%>

<tr>
<td><%=c.getId()%></td>
<td><%=c.getName()%></td>
<td><%=c.getPhone()%></td>
<td><%=c.getEmail()%></td>
<td><%=c.getCategory()%></td>
</tr>

<%
}
%>

</table>

<br>

<a href="viewContacts.jsp">Back</a>

</body>
</html>