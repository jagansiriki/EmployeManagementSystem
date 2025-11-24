package com.flm.utils;

public class Constants {
	
	
	public static final String URL ="jdbc:mysql://localhost:3306/webprojects";
	
	public static final String USERNAME="root";
	
	public static final String PASSWORD="root";
	
	public static final String INSERTED_USERS = "INSERT INTO USERS (Email, Password) VALUES(?,?)";
	
	public static final String GET_USER = "SELECT * FROM USERS WHERE EMAIL=?";

	public static final String GET_All_EMPLOYEES = "SELECT * FROM EMPLOYEES";
	
	public static final String GET_EMPLOYEE = "SELECT * FROM EMPOYEES WHERE ID=?";

	public static final String SAVE_EMPLOYEES = "INSERTED INTO EMPLOYEES(NAME,AGE,EMAIL,PHONENUMBER,SALARY)VALUES(?,?,?,?,?)";

	public static final String UPDATE_EMPLOYEE = "UPDATE EMPLOYEES SET NAME=?,AGE=?,MAIL=?,PHONE_NUMBER=?,SALARY=?";
	
	public static final String DELETE_EMPLOYEES = "DELETE FROM EMPLOYES WHERE EMPID=?";
	
	

}

 