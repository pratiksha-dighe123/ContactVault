<%@page import="java.util.*"%>
<%@page import="com.contactvault.entity.*"%>
<%@page import="com.contactvault.dao.*"%>
<%@page import="com.contactvault.db.DBConnection"%>

<%
User user = (User)session.getAttribute("userObj");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

ContactDAO dao =
new ContactDAO(DBConnection.getConnection());

List<Contact> list =
dao.getAllContacts(user.getId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>View Contacts</title>

<link rel="stylesheet" href="css/style.css">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

<style>

table{
    width:100%;
    border-collapse:collapse;
}

th,td{
    border:1px solid #ddd;
    padding:10px;
    text-align:center;
}

th{
    background:#0d6efd;
    color:white;
}

</style>

</head>

<body>

<%@ include file="navbar.jsp" %>

<div class="container">

    <h2 class="text-center mt-4">
        My Contacts
    </h2>

    <br>

    <!-- Search Form -->

    <form action="search.jsp" method="get">

        <input type="text"
               name="keyword"
               placeholder="Search by Name or Phone">

        <button type="submit"
                class="btn btn-primary">

            Search

        </button>

    </form>

    <br>

    <table>

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Phone</th>
            <th>Email</th>
            <th>Category</th>
            <th>Action</th>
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

            <td>

                <a class="btn btn-warning btn-sm"
                   href="editContact.jsp?id=<%=c.getId()%>">

                    Edit

                </a>

                <a class="btn btn-danger btn-sm"
                   href="deleteContact?id=<%=c.getId()%>"
                   onclick="return confirm('Are you sure?')">

                    Delete

                </a>

            </td>

        </tr>

        <%
        }
        %>

    </table>

    <br>

    <a href="dashboard.jsp"
       class="btn btn-success">

        Back Dashboard

    </a>

</div>

</body>
</html>