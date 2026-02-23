package com.javaweb.converter;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.untils.MapUtil;

@Component
public class BuildingSearchBuilderConverter {
	public BuildingSearchBuilder toBuildingSearchBuilder(Map<String,Object> params, List<String> TenPho) {
		BuildingSearchBuilder buildingSearchBuilder = new BuildingSearchBuilder.Builder()
				                                                               .setHoTen(MapUtil.getObject(params, "hoten", String.class))
				                                                               .setSDT(MapUtil.getObject(params, "sdt", Long.class) != null 
				                                                               ? MapUtil.getObject(params, "sdt", Long.class) : 0L)
				                                                        .setMaToaNha(MapUtil.getObject(params, "matoanha", Long.class) != null 
				                                                               ? MapUtil.getObject(params, "matoanha", Long.class) : 0L)
				                                                               .setTenPho(MapUtil.getObject(params, "tenPho", String.class))
				                                                               .setEmail(MapUtil.getObject(params, "email", String.class))
				                                                               .setQuan(MapUtil.getObject(params, "quan", String.class))
				                                                               .setTenToaNha(MapUtil.getObject(params, "tentoanha", String.class))
				                                                               .buil();
		
		return buildingSearchBuilder;	
	}

}
