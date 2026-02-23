package com.javaweb.repository;

import com.javaweb.repository.entity.PhoEntity;

public interface TenPhoRepository {
	PhoEntity findNameByMaToaNha(Long MaPho);

}
