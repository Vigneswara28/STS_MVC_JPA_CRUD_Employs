<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<html>
	<head><link rel="stylesheet" type="text/css" href="/css/style.css"></head>
		<body>
			<form action="/save" method="post">
				<h2>Insert Records</h2>
				<label>Enter the Employ Name:</label>
				<input type="text" name="ename"><br></br>
				<label>Enter the Employ Salary:</label>
				<input type="text" name="esal"><br></br>
			    <input class="button" type="submit" value="save">
				
			</form>
		</body>
</html>