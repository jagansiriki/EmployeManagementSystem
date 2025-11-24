package com.flm.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.flm.dao.EmployeeDao;
import com.flm.model.Employee;
  

@WebServlet("/addEmployees")
public class AddEmployee extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request,response);
		
	}
	


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String name = request.getParameter("name");
		int age = Integer.parseInt(request.getParameter("age"));
		String email = request.getParameter("email");
		String phonenumber = request.getParameter("PhoneNumber");
		Double salary = Double.parseDouble(request.getParameter("salary"));
		
		Employee emp = new Employee(name, age, email, phonenumber, age);
		EmployeeDao employeeDao = new EmployeeDao();
		employeeDao.addEmploye(emp); 
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("employees");
		requestDispatcher.forward(request, response);
	}

}
