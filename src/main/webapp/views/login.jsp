<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
</head>
<body>
    <h2>Login Form</h2>
    <c:if test="${not empty message}">
        <p style="color: ${message.contains('successfully') ? 'green' : 'red'}">${message}</p>
    </c:if>
    <c:url value="/login" var="url"/>
    <form action="${url}" method="post">
        <label>Username:</label><br>
        <input name="username" value="${username}" required><br>
        <label>Password:</label><br>
        <input name="password" value="${password}" required><br>
        <input type="checkbox" name="remember-me"> Remember me?<br>
        <hr>
        <button type="submit">Login</button>
    </form>
</body>
</html>