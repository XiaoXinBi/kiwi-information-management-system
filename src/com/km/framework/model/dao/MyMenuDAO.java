package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.MyMenu;

public interface MyMenuDAO {
	public List<MyMenu> findBySql(String sql);
}
