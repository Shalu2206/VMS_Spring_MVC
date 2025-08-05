<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<% request.getAttribute("id"); %>
	
	<form action="delete" method="get">
	<input type="number" placeholder="Enter the id" name="id"><br><br>
	<button type="submit">Delete</button>
	</form>
</body>
</html>