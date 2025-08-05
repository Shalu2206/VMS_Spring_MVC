<%@page import="com.spring.vms.entity.Vehicle"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%List<Vehicle> vehicleList = (List<Vehicle>) request.getAttribute("vehicles"); %>

<h1>Update the vehicle details </h1>
	<form action="update" method="post">
	<input type="number" value=<%= vehicleList.get(1) %> name="id" disabled="disabled">
	<input type="text" value=<%= vehicleList.get(2) %> name="model"><br><br>
	<input type="text" value=<%= vehicleList.get(3) %> name="brand"><br><br>
	<input type="text" value=<%= vehicleList.get(4) %> name="type"><br><br>
	<input type="number" value=<%= vehicleList.get(5) %> name="price"><br><br>
	<button type="submit">update</button>
	</form>
</body>
</html>