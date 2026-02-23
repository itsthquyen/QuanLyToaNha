package com.javaweb.repository.Custom.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.springframework.stereotype.Repository;

import com.javaweb.repository.TenPhoRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.PhoEntity;
@Repository
public class TenPhoRepositoryImpl implements TenPhoRepository{
	static final String DB_URL = "jdbc:mysql://localhost:3306/quanlytoanha";
	static final String USER = "root";
	static final String PASS = "123456";
	
	@Override
	public PhoEntity findNameByMaToaNha(Long MaPho) {
		String sql = "select p.tenpho from pho p where p.mapho = " + MaPho + " ";
		PhoEntity phoEntity = new PhoEntity();
		try(Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while(rs.next()) {
				phoEntity.setTenPho(rs.getString("tenpho"));
	
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return phoEntity;
	}

}
