<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page isErrorPage="true" %> 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form:form action="/creatingTeam" method="POST" modelAttribute="team">
		<p>
			<form:label path="teamName">Team Name:</form:label>

			<form:input type="text" path="teamName" />
		</p>
		
		<p>Summary</p>
		<form:errors path="teamName" />
		<br>
		<input type="submit" value="Submit" />
	</form:form>

		
</body>
</html>