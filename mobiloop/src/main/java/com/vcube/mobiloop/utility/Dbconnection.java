package com.vcube.mobiloop.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class Dbconnection {
	Connection con = null;
	public Connection getconnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch66_78","root","root");
		}catch(Exception e) {
			System.out.println(e);
		}
		
		return con;
		
	}

}
