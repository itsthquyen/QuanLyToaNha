package com.javaweb.api;

import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.javaweb.model.BuildingDTO;
import com.javaweb.model.BuildingRequestDTO;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.ToaNhaEntity;
import com.javaweb.service.BuildingService;
	
@RestController
@PropertySource("classpath:application.properties")
@Transactional
public class BuildingAPI {
	@Autowired
	private BuildingService buildingService;
	
	@Autowired
    private BuildingRepository buildingRepository;
	
	
	@Value("${dev.nguyen}")
	private String data;
	
	@PersistenceContext
	private EntityManager entityManager;
	@GetMapping(value="/api/building/")
    public List<BuildingDTO> getBuilding(@RequestParam Map<String,Object> params,
    		                             @RequestParam(name="TenPho", required = false) List<String> TenPho) {
		List<BuildingDTO> result = buildingService.findAll(params, TenPho);
		return result;
	} 
	
	@GetMapping(value="/api/building/{hoten}")
    public BuildingDTO getBuildingByID(@PathVariable String hoten) {
		BuildingDTO result = new BuildingDTO();
		List<BuildingEntity> buildingEntity = buildingRepository.findByHotenContaining(hoten);
		return result;
	} 
	
	
	
//	
//	public void valiDate(BuildingDTO buildingDTO) {
//		if(buildingDTO.getHoTen() == null || buildingDTO.getHoTen() == "" || buildingDTO.getSDT() == null) {
//			throw new FielRequiredException("Ten KH hoac SDT trong");
//		}
//	}
	
//	@RequestMapping(value="/api/building/", method = RequestMethod.POST)
//	public void getBuilding2(@RequestBody BuildingDTO BuildingDTO) {
//		System.out.print("ok"); 
//	}
	
	@PostMapping(value="/api/building/")
	public void creatBuilding(@RequestBody BuildingRequestDTO buildingRequestDTO) {
		BuildingEntity buildingEntity = new BuildingEntity();
		buildingEntity.setHoten(buildingRequestDTO.getHoten());
		buildingEntity.setSdt(buildingRequestDTO.getSdt());
		ToaNhaEntity toaNhaEntity = new ToaNhaEntity();
		toaNhaEntity.setMatoanha(buildingRequestDTO.getMatoanha());
		buildingEntity.setEmail(buildingRequestDTO.getEmail());
		buildingEntity.setToanha(toaNhaEntity);
		entityManager.persist(buildingEntity);
		System.out.print("ok");
		
	}
	
	@PutMapping(value="/api/building/")
	public void updateBuilding(@RequestBody BuildingRequestDTO buildingRequestDTO) {
//		BuildingEntity buildingEntity = new BuildingEntity();
		BuildingEntity buildingEntity = buildingRepository.findById(buildingRequestDTO.getMakh()).get();
		buildingEntity.setMakh(buildingRequestDTO.getMakh());
		buildingEntity.setHoten(buildingRequestDTO.getHoten());
		buildingEntity.setSdt(buildingRequestDTO.getSdt());
		buildingEntity.setEmail(buildingRequestDTO.getEmail());
		ToaNhaEntity toaNhaEntity = new ToaNhaEntity();
		toaNhaEntity.setMatoanha(buildingRequestDTO.getMatoanha());
		buildingEntity.setToanha(toaNhaEntity);
		buildingRepository.save(buildingEntity);
		System.out.print("ok");
		
	}
	
	@DeleteMapping(value="/api/building/{ids}")
	public void deleteBuilding(@PathVariable Long[] ids) {
		buildingRepository.deleteByMakhIn(ids);
	}
}
