package com.flm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.flm.model.User;
import com.flm.utils.Constants;
import com.flm.utils.DBConnections;

public class UserDao {
	
	public void saveuser(User user) {
		
		Connection connection;
		try {
			connection = DBConnections.getConnection();
			
			PreparedStatement statement = connection.prepareStatement(Constants.INSERTED_USERS);
			
			statement.setString(1, user.getEmail());
			statement.setString(2, user.getPassword());
			
			statement.executeUpdate();
		} catch (ClassNotFoundException | SQLException e ) {
	
			e.printStackTrace();
		} 
	}
		public boolean validateUser(User user) {
			
			Connection connection;
			try {
				connection = DBConnections.getConnection();
				PreparedStatement statement = connection.prepareStatement(Constants.GET_USER);
				
				statement.setString(1,user.getEmail());
				ResultSet resultset = statement.executeQuery();
				
				String email=null;
				String password=null;//we have to put a string mail/password=null outside of  loop because of call multiple times 
				
				while(resultset.next()) {
					email = resultset.getString(1);
				    password = resultset.getString(2);
					
				}
				return (user.getEmail().equals(email)&& user.getPassword().equals(password)); //login data from user and getting data from database its checks...
					
				                                                                              // Instead of if( condition ){
				                                                                              //      return true;
				                                                                              //              }
				                                                                              //      return false;
			}catch (ClassNotFoundException e) {
				
				e.printStackTrace();
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
			return false;
			
		}
		

	}


