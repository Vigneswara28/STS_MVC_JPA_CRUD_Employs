<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<br>
	<head><link rel="stylesheet" type="text/css" href="/css/style.css"></head>
	<body>
		
		<form action="/update" method="post">
			<h2>Update Records</h2>
		Enter ID:<input type="text" name="eid"><br></br>
		Enter new Name:<input type="text" name="ename"><br></br>
		Enter updated Salary:<input type="text" name="esal"><br></br>
		<input type="submit" value="update">
		</form>
		
	</body>
</html>