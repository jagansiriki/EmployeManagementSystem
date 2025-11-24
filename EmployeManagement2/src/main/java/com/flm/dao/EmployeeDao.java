package com.flm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.flm.model.Employee;
import com.flm.utils.Constants;
import com.flm.utils.DBConnections;

public class EmployeeDao {
	
	public List<Employee> getAllEmployee() {
		List<Employee>employees=new ArrayList<Employee>();
		
		try {
			Connection connection = DBConnections.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.GET_All_EMPLOYEES);
		    ResultSet resultset = statement.executeQuery();
			
		    while(resultset.next()) {
			int empId = resultset.getInt(1);
			String name = resultset.getString(2);
			int age = resultset.getInt(3);
			String email = resultset.getString(4);
			String phone_number = resultset.getString(5);
			double salary = resultset.getDouble(6);
			
			Employee emp = new Employee(empId,name,age,email,phone_number,salary);
			employees.add(emp);
			
			}
		   
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		return employees;
	}
        public void addEmploye(Employee employee) {
        	
        	try {
				Connection connection = DBConnections.getConnection();
				PreparedStatement statement = connection.prepareStatement(Constants.SAVE_EMPLOYEES);
				statement.setString(1, employee.getName());
				statement.setInt(2,employee.getAge());
				statement.setString(3,employee.getEmail());
				statement.setString(4,employee.getPhone_number());
				statement.setDouble(5,employee.getSalary());
			    statement.executeUpdate();
        	
        	  } 
            catch (ClassNotFoundException | SQLException e) {
				
				e.printStackTrace();
			}
        
        }
        
        public Employee getEmployee(int empId) {
        	 Employee emp=null;
        	try {
           Connection connection = DBConnections.getConnection();
           PreparedStatement statement = connection.prepareStatement(Constants.GET_EMPLOYEE );
           statement.setInt(1, empId);
           ResultSet resultset = statement.executeQuery();
          
           while(resultset.next()) {
        	   
   			String name = resultset.getString(2);
   			int age = resultset.getInt(3);
   			String email = resultset.getString(4);
   			String phone_number = resultset.getString(5);
   			double salary = resultset.getDouble(6);
   			emp = new Employee(empId,name,age,email,phone_number,salary);
   			
        	   
           }
          
        	}catch (ClassNotFoundException | SQLException e) {
				
				e.printStackTrace();
			}
        	return emp;
        }
        
        public void updateEmployee(Employee employee) {
        	try {
				Connection connection = DBConnections.getConnection();
				PreparedStatement statement = connection.prepareStatement(Constants.UPDATE_EMPLOYEE);
				statement.setString(1, employee.getName());
				statement.setInt(2,employee.getAge());
				statement.setString(3,employee.getEmail());
				statement.setString(4,employee.getPhone_number());
				statement.setDouble(5,employee.getSalary());
			    statement.setInt(6, employee.getEmpId());
			    statement.execute();
				
			} catch (ClassNotFoundException | SQLException e) {
				
				e.printStackTrace();
			}
        }
        
        public void deleteEmployee(int id) {
        	
        	try {
				Connection connection = DBConnections.getConnection();
				PreparedStatement statement = connection.prepareStatement(Constants.DELETE_EMPLOYEES);
			    statement.setInt(1, id);
			    statement.executeUpdate();
			    
			} catch (ClassNotFoundException | SQLException e) {
				
				e.printStackTrace();
			}
        	
        }
}
