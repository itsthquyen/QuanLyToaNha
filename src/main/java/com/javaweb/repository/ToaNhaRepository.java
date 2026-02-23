package com.javaweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaweb.repository.entity.ToaNhaEntity;

public interface ToaNhaRepository extends JpaRepository<ToaNhaEntity, Long> {
//	ToaNhaEntity findByMaToaNha(Long MaToaNha);

}
