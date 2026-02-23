package com.javaweb.repository.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "toanha")
public class ToaNhaEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long matoanha;
	
	@Column(name = "tentoanha")
	private String TenToaNha;
	
	@Column(name = "diachi")
	private String DiaChi;
	
//	@Column(name = "MaPho")
//	private int MaPho;
	
	@OneToMany(mappedBy = "toanha", fetch = FetchType.LAZY)
	private List<BuildingEntity> items = new ArrayList<>();
	
	@ManyToOne
	@JoinColumn(name = "mapho")
	private PhoEntity pho;

	public long getMatoanha() {
		return matoanha;
	}

	public void setMatoanha(long l) {
		this.matoanha =  l;
	}

	public String getTenToaNha() {
		return TenToaNha;
	}

	public void setTenToaNha(String tenToaNha) {
		TenToaNha = tenToaNha;
	}

	public String getDiaChi() {
		return DiaChi;
	}

	public void setDiaChi(String diaChi) {
		DiaChi = diaChi;
	}

	public List<BuildingEntity> getItems() {
		return items;
	}

	public void setItems(List<BuildingEntity> items) {
		this.items = items;
	}

	public PhoEntity getPho() {
		return pho;
	}

	public void setPho(PhoEntity pho) {
		this.pho = pho;
	}

	

	

}
