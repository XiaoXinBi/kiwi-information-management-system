package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.MisFunction;

public interface MisFunctionDAO {
	public List<MisFunction> findByMenuId(String menuId);
	public List<MisFunction> findByMenuIdAndRoleId(String menuId, String roleId);
	
	public MisFunction findByMisFunctionId(String misFunctionId);
}
