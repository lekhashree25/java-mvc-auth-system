<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="in.sp.mvcarchi.User" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profile</title>
</head>
<body>

<%
    User user = (User) session.getAttribute("user_details");
    if (user == null) {
        response.sendRedirect("login.html");
        return; //this will stop the execution of rest of the code 
    }
%>

<h1>Welcome Guys!</h1>
<h2>
    Name: <%= user.getName() %> <br>
    Mail: <%= user.getMail() %> <br>
    City: <%= user.getCity() %>
</h2>

<a href="Logout">Logout</a>

</body>
</html>
