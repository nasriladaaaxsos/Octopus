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
<table>
	<tr>
		<th>Team name</th>
	</tr>
	<c:forEach var="team" items="${teams}">
	<tr>
		<td>${team.id}</td>
		<td>${team.teamName}</td>
	</tr>
	</c:forEach>
</table>

</body>
</html>