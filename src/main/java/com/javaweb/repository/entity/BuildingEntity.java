package com.javaweb.repository.entity;

import java.util.jar.Attributes.Name;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name = "khachhang")
public class BuildingEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long makh;
	
	@Column(name = "hoten")
	private String hoten;
	
//	@Column(name = "MaToaNha")
//	private long MaToaNha;
	
	@Column(name = "sdt")
	private Long sdt;
	
	public long getMakh() {
		return makh;
	}

	public void setMakh(long makh) {
		this.makh = makh;
	}

	public String getHoten() {
		return hoten;
	}

	public void setHoten(String hoten) {
		this.hoten = hoten;
	}

	public Long getSdt() {
		return sdt;
	}

	public void setSdt(Long sdt) {
		this.sdt = sdt;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public ToaNhaEntity getToanha() {
		return toanha;
	}

	public void setToanha(ToaNhaEntity toanha) {
		this.toanha = toanha;
	}

	@Column(name = "email")
	private String email;
//	private String TenToaNha;
//	private String TenPho;
//	private String Quan;

	@ManyToOne
	@JoinColumn(name = "matoanha")
	private ToaNhaEntity toanha;
	
	

	
}
