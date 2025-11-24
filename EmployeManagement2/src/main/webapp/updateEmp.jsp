
<%@page import="com.flm.model.Employee"%>
<%@page import="com.flm.dao.EmployeeDao"%>
<%@page import="com.mysql.cj.protocol.Resultset"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.Connection"%>
<%@page import="com.flm.utils.DBConnections"%>
<%@ page import="com.flm.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%
   int empId = Integer.parseInt(request.getParameter("id"));
    EmployeeDao employeeDao = new EmployeeDao();
    Employee emp = employeeDao.getEmployee(empId);

%>

<h1>Update Employees</h1>
<form action="update"method="post">
EmpId:<input type="text" name="id" value="<%=emp.getEmpId()%>">
Name:<input type="text" name="name" value="<%=emp.getName()%>"><br><br>
Age :<input type="number" name="age"value="<%=emp.getAge()%>"><br><br>
Email:<input type="email" name="email"value="<%=emp.getEmail()%>"><br><br>
phone Number:<input type="number" name="phoneNumber"value="<%=emp.getPhone_number()%>"><br><br>
salary:<input type="number" name="salary"value="<%=emp.getSalary()%>"><br><br>
<input type="submit" value="Update">
</form>

</body>
</html>