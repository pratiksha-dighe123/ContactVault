<%@ page import="com.contactvault.entity.User"%>
<%@ page import="com.contactvault.dao.ContactDAO"%>
<%@ page import="com.contactvault.db.DBConnection"%>

<%
User user = (User)session.getAttribute("userObj");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

ContactDAO dao =
new ContactDAO(DBConnection.getConnection());

int totalContacts =
dao.getTotalContacts(user.getId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Dashboard</title>

<link rel="stylesheet" href="css/style.css">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

</head>

<body>

<%@ include file="navbar.jsp" %>

<div class="container">

    <div class="card dashboard-card">

        <h1>
            Welcome, <%= user.getName() %>
        </h1>

        <hr>

        <h2>Total Contacts</h2>

        <h1>
            <%= totalContacts %>
        </h1>

    </div>

    <div class="card">

        <h3>Quick Actions</h3>

        <br>

        <a href="addContact.jsp"
           class="btn btn-primary">

            Add Contact

        </a>

        <a href="viewContacts.jsp"
           class="btn btn-success">

            View Contacts

        </a>

        <a href="logout"
           class="btn btn-danger">

            Logout

        </a>

    </div>

</div>

</body>
</html>