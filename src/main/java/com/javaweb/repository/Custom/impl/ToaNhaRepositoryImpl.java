package com.javaweb.repository.Custom.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.springframework.stereotype.Repository;

import com.javaweb.repository.TenPhoRepository;
import com.javaweb.repository.ToaNhaRepository;
import com.javaweb.repository.entity.ToaNhaEntity;
import com.javaweb.untils.ConnectionJDBCUtil;


public class ToaNhaRepositoryImpl{
//	static final String DB_URL = "jdbc:mysql://localhost:3306/quanlytoanha";
//	static final String USER = "root";
//	static final String PASS = "123456";
//	@Override
//	public ToaNhaEntity findByMaToaNha(Long MaToaNha) {
//	     	String sql = "select tn.TenToaNha, tn.MaPho from toanha tn where tn.MaToaNha = " + MaToaNha + "; ";
//	     	ToaNhaEntity toaNhaEntity = new ToaNhaEntity();
//			try(Connection conn = ConnectionJDBCUtil.getConnection();
//					Statement stmt = conn.createStatement();
//					ResultSet rs = stmt.executeQuery(sql)) {
//				while(rs.next()) {
//					toaNhaEntity.setTenToaNha(rs.getString("TenToaNha"));
////					toaNhaEntity.setMaPho(rs.getLong("MaPho"));
//				}
//			}
//			catch (SQLException e) {
//				e.printStackTrace();
//			}
//			
//	
//		return toaNhaEntity;
//	}

}
