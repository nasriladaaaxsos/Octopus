<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page isErrorPage="true" %>    

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Reg</title>
</head>
<body>

<form:form action="/reg" method="POST" modelAttribute="user">
  <p>
        <form:label path="firstname">Firstname:</form:label>
       
        <form:input path="firstname"/>
    </p>
    <p>
        <form:label path="lastname">Lastname:</form:label>
       
        <form:input path="lastname"/>
    </p>
    <p>
        <form:label path="email">Email:</form:label>
       
        <form:input path="email"/>
    </p>
       <p>
        <form:label path="password">Password:</form:label>
        
        <form:input path="password"/>
    </p>
   
   <p> Summary</p>
    <form:errors path="firstname"/> <br>
    <form:errors path="lastname"/><br>
    <form:errors path="email"/><br>
   <form:errors path="password"/><br>
<input type="submit" value="Submit" />
</form:form>

</body>
</html>