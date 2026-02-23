package com.javaweb.untils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.context.annotation.PropertySource;


public class ConnectionJDBCUtil {
	static final String DB_URL = "jdbc:mysql://localhost:3306/quanlytoanha";
	static final String USER = "root";
	static final String PASS = "123456";
	
	public static Connection getConnection() {
		Connection conn = null;
		try {
			conn = DriverManager.getConnection(DB_URL, USER, PASS);
		}
		catch (SQLException ex) {
		    ex.printStackTrace();
		}
		return conn;
	}

}
