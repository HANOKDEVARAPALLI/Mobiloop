package com.vcube.mobiloop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.vcube.mobiloop.model.User;
import com.vcube.mobiloop.utility.Dbconnection;

public class UserDAOImpl implements UserDAO {
	boolean status=false;

	@Override
	public boolean registerUser(User user) {
		try {
			Connection con = new Dbconnection().getconnection();
			
			String sql="Insert into users(full_name,email,password,phone_number,role) values(?,?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1,user.getFullName());
			ps.setString(2,user.getEmail() );
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getPhoneNumber());
			ps.setString(5, user.getRole());
			int rows=ps.executeUpdate();
			if(rows>0) {
				status=true;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public User loginUser(String email, String password) {
		User user=null;
		try {
			Connection con = new Dbconnection().getconnection();
			String sql="select * from users where email=? and password =? ";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				user = new User();
				user.setUserId(rs.getInt("user_id"));
				user.setFullName(rs.getString("full_name"));
				user.setEmail(rs.getString("email"));
				user.setPassword(rs.getString("password"));
	            user.setPhoneNumber(rs.getString("phone_number"));
	            user.setRole(rs.getString("role"));
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		return user;
	}

	@Override
	public List<User> getAllUsers() {
		

		    List<User> userList = new ArrayList<>();

		    try {
		        Connection con = new Dbconnection().getconnection();

		        String sql = "SELECT * FROM users";

		        PreparedStatement ps = con.prepareStatement(sql);

		        ResultSet rs = ps.executeQuery();

		        while(rs.next()) {

		            User user = new User();

		            user.setUserId(rs.getInt("user_id"));
		            user.setFullName(rs.getString("full_name"));
		            user.setEmail(rs.getString("email"));
		            user.setPassword(rs.getString("password"));
		            user.setPhoneNumber(rs.getString("phone_number"));
		            user.setRole(rs.getString("role"));

		            userList.add(user);
		        }

		    } catch(Exception e) {
		        e.printStackTrace();
		    }

		   
		
		  return userList;
	}
	
	

	@Override
	public boolean deleteUser(int userId) {
		boolean status = false;

	    try {
	        Connection con = new Dbconnection().getconnection();

	        String sql = "DELETE FROM users WHERE user_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, userId);

	        int rows = ps.executeUpdate();

	        if(rows > 0) {
	            status = true;
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
		
	}

}
