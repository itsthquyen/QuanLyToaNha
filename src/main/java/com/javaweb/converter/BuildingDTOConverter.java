package com.javaweb.converter;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.javaweb.model.BuildingDTO;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.ToaNhaEntity;

@Component
public class BuildingDTOConverter {
	
//	@Autowired
//	private ToaNhaRepository toaNhaRepository;
//	
//	@Autowired
//	private TenPhoRepository tenPhoRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	public BuildingDTO toBuildingDTO (BuildingEntity item) {
		BuildingDTO building = modelMapper.map(item, BuildingDTO.class);
		ToaNhaEntity toaNhaEntity = item.getToanha();
	    building.setTenToaNha(toaNhaEntity.getTenToaNha());
//	    PhoEntity phoEntity = tenPhoRepository.findNameByMaToaNha((long) toaNhaEntity.getMaPho());
//	    building.setTenPho(phoEntity.getTenPho());
//	    building.setHoTen(item.getHoTen());
//	    building.setEmail(item.getEmail());	
//	    building.setMaToaNha(item.getMaToaNha());
	    
		return building;
		
	}

}
