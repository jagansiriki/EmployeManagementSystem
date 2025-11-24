package com.flm.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.flm.dao.UserDao;
import com.flm.model.User;
import com.flm.utils.Constants;
import com.flm.utils.DBConnections;


@WebServlet("/Login")
public class LoginServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request,response);
	
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		User user = new User(email,password);
	    UserDao userDao=new UserDao();
	     
		boolean isValid = userDao.validateUser(user);
			
		if(isValid) {
			HttpSession session = request.getSession();
			String name= user.getEmail().split("@")[0]; 
			session.setAttribute("email", name);
			
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("employees");
		    requestDispatcher.forward(request, response);

			
		}else {
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("Index.html");
		    requestDispatcher.forward(request, response);
		}
		
		
				
	}
	
}
