package com.javaweb.repository.Custom.impl;

import java.lang.reflect.Field;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Repository;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.repository.Custom.BuildingRepositoryCustom;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.untils.NumberUtil;
import com.javaweb.untils.StringUntil;
@Repository

public class BuildingRepositoryImpl implements BuildingRepositoryCustom{
	@PersistenceContext
	private EntityManager entityManager;
	public static void joinTable(BuildingSearchBuilder buildingSearchBuilder, StringBuilder sql) {
		String TenToaNha = buildingSearchBuilder.getTenToaNha();
		if(StringUntil.checkString(TenToaNha)) {
			sql.append(" JOIN toanha tn on b.matoanha = tn.matoanha ");
		}
		
		String TenPho = buildingSearchBuilder.getTenPho();
		if(StringUntil.checkString(TenPho)) {
			sql.append(" join pho p on tn.mapho = p.mapho");
		}
	}
	
	public static void queryNomal(BuildingSearchBuilder buildingSearchBuilder, StringBuilder where) {
	    try {
	        Field[] fields = BuildingSearchBuilder.class.getDeclaredFields();
	        for (Field item : fields) {
	            item.setAccessible(true);
	            String fielName = item.getName();
	            if (!fielName.equals("tentoanha") && !fielName.equals("tenpho") && !fielName.equals("quan")) {
	                
	                Object fieldValue = item.get(buildingSearchBuilder);
	                if (fieldValue != null) { 
	                    String value = fieldValue.toString();
	                    if (StringUntil.checkString(value)) {
	                        if (NumberUtil.isNumber(value)) {
	                            where.append(" and b." + fielName + " = " + value);
	                        } else {
	                            where.append(" and b." + fielName + " like '%" + value + "%' ");
	                        }
	                    }
	                }
	            }
	        }
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}

    
    public static void querySpecial(BuildingSearchBuilder buildingSearchBuilder, StringBuilder where) {
		String TenToaNha = buildingSearchBuilder.getTenToaNha();
		if(StringUntil.checkString(TenToaNha)) {
			where.append(" and tn.tenToaNha = '" + TenToaNha + "'");
		}
//		java 7
//		if(TenPho != null && TenPho.size() != 0 ) {
//			List<String> code = new ArrayList<>();
//			for(String item : TenPho) {
//				code.add("'" + item + "'");
//			}
//			where.append(" and p.TenPho IN(" + String.join(",", code) + ")");
//		}
		
//		java8
		String TenPho = buildingSearchBuilder.getTenPho();
		if(StringUntil.checkString(TenPho) ) {
			where.append(" and p.tenPho = '" + TenPho + "'");
		}
		
		String quan = buildingSearchBuilder.getQuan();
		if(StringUntil.checkString(quan)) {
			where.append(" and p.quan = '" + quan + "'");
		}
		
	}

//	@Override
	public List<BuildingEntity> findAll(BuildingSearchBuilder buildingSearchBuilder) {
		StringBuilder sql = new StringBuilder("select b.* from khachhang b");
		joinTable(buildingSearchBuilder, sql);
		StringBuilder where = new StringBuilder(" where 1=1 ");
		queryNomal(buildingSearchBuilder, where);
		querySpecial(buildingSearchBuilder, where);
		sql.append(where);
		Query query = entityManager.createNativeQuery(sql.toString(), BuildingEntity.class);
//		List<BuildingEntity> result = new ArrayList<>();
//		try(Connection conn = ConnectionJDBCUtil.getConnection();
//				Statement stmt = conn.createStatement();
//				ResultSet rs = stmt.executeQuery(sql.toString());) {
//			while(rs.next()) {
//				BuildingEntity building = new BuildingEntity();
//				building.setHoten(rs.getString("hoten"));
////				building.setMaToaNha(rs.getLong(MaToaNha"));
////				building.setTenPho(rs.getString("TenPho"));
////				building.setTenToaNha(rs.getString("TenToaNha"));
////				building.setQuan(rs.getString("Quan"));
//				building.setEmail(rs.getString("Email"));
//				result.add(building);
//			}
//		}
//		catch (SQLException e) {
//			e.printStackTrace();
//		}
		
		
		return query.getResultList();
	}



}
