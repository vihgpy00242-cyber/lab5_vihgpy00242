<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Send Email</title>
</head>
<body>
    <h2>Send Email Form</h2>
    <c:if test="${not empty message}">
        <p style="color: green;">${message}</p>
    </c:if>
    <c:if test="${not empty error}">
        <p style="color: red;">${error}</p>
    </c:if>
    <c:url value="/send-email" var="url"/>
    <form action="${url}" method="post">
        <label>From:</label><br>
        <input type="email" name="from" required><br>
        <label>To:</label><br>
        <input type="email" name="to" required><br>
        <label>Subject:</label><br>
        <input type="text" name="subject" required><br>
        <label>Body:</label><br>
        <textarea name="body" rows="5" cols="50" required></textarea><br>
        <button type="submit">Send Email</button>
    </form>
</body>
</html>