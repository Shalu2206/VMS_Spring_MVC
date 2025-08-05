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
<% List<Vehicle> vehiclesList = (List<Vehicle>) request.getAttribute("vehicles"); %>

	<table border="1" style= "border-collapse: collapse;">
<tr>
<th>ID</th>

<th>BRAND</th>
<th>MODEL</th>
<th>TYPE</th>
<th>PRICE</th>


</tr>

<% for(Vehicle vehicleList : vehiclesList){  %>
	
	<tr>
	<td><%=vehicleList.getId() %></td>
	<td><%=vehicleList.getModel() %></td>
	<td><%=vehicleList.getBrand() %></td>
	<td><%=vehicleList.getType()%></td>
	<td><%=vehicleList.getPrice() %></td>
	<td><button>
	<a href="Update.jsp?id=<%=vehicleList.getId() %>">Update</a>
	</button></td>
	
	</tr>

<% }%>

</table>

</body>
</html>