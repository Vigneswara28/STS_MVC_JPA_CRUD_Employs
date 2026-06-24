<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<br>
	<head><link rel="stylesheet" type="text/css" href="/css/style.css"></head>
	<body>
		<form>
		<h2>Employee Records</h2><br></br>
		<table>
			<tr class="Headings">
				<td>ID</td>
				<td>Name</td>
				<td>Salary</td>
			</tr>
			<c:forEach var="emp" items="${records}">
				<tr>
					<td>${emp.eid}</td>
					<td>${emp.ename}</td>
					<td>${emp.esal}</td>
				</tr>
			</c:forEach>
		</table>
		
		<a class="back-btn" href="/open">Back to Home</a>
		</form>
		
	</body>
</html>























































































