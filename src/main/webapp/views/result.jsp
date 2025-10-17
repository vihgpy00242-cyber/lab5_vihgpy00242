<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Result</title>
</head>
<body>
    <h2>Staff Information</h2>
    <p>Fullname: ${staff.fullname}</p>
    <p>Birthday: ${staff.birthday}</p>
    <p>Gender: ${staff.gender ? 'Male' : 'Female'}</p>
    <p>Hobbies: ${staff.hobbies}</p>
    <p>Country: ${staff.country}</p>
    <p>Salary: ${staff.salary}</p>
</body>
</html>