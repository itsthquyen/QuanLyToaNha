package com.javaweb.repository.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "pho")
public class PhoEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long mapho;
	
	@Column(name = "tenpho")
	private String TenPho;
	
	@Column(name = "quan")
	private String Quan;
	
	@OneToMany(mappedBy = "pho", fetch = FetchType.LAZY)
	private List<ToaNhaEntity> items = new ArrayList<>();

	public long getMapho() {
		return mapho;
	}

	public void setMapho(long mapho) {
		this.mapho = mapho;
	}

	public String getTenPho() {
		return TenPho;
	}

	public void setTenPho(String tenPho) {
		TenPho = tenPho;
	}

	public String getQuan() {
		return Quan;
	}

	public void setQuan(String quan) {
		Quan = quan;
	}

	public List<ToaNhaEntity> getItems() {
		return items;
	}

	public void setItems(List<ToaNhaEntity> items) {
		this.items = items;
	}


}
