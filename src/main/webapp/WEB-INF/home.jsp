<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page isErrorPage="true" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login and Registration</title>
</head>
<body>
	<h1>Registration</h1>
	
	<form:form method="POST" action="registration" modelAttribute="users">
	
	<label for="firstname">User Name:</label>
	<form:input path="firstname"/>
	<form:errors path="firstname" />
	
	<label for="lastname">Last Name:</label>
	<form:input path="lastname"/>
	<form:errors path="lastname" />
	
	<label for="email">Email:</label>
	<form:input path="email"/>
	<form:errors path="email" />
	
	<label for="password">Password:</label>
	<form:password path="password"/>
	<form:errors path="password" />
	
	<label for="confirm">Confirm Password</label>
	<form:password path="confirm"/>
	<form:errors path="confirm" />
	
	<button type="submit">Submit</button>
	</form:form>
	
	<h1>Login</h1>
	
	<form:form method="POST" action="login" modelAttribute="userLogin">
	
	<label for="email">Email:</label>
	<form:input path="email"/>
	<form:errors path="email" />
	
	<label for="password">Password:</label>
	<form:password path="password"/>
	<form:errors path="password" />
	
	
	<button type="submit">Login</button>
	</form:form>
	
</body>
</html>