package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.MyMenuDAO;
import com.km.framework.model.entity.MyMenu;
import com.km.framework.model.util.DBUtil;

public class MyMenuDAOImpl implements MyMenuDAO {

	@Override
	public List<MyMenu> findBySql(String sql) {
		DBUtil dbUtil = new DBUtil();
		List<MyMenu> list = new ArrayList<MyMenu>();
		ResultSet rs = dbUtil.query(sql);
		try {
			while(rs.next()) {
				MyMenu tempMyMenu = new MyMenu();
				tempMyMenu.setMenuId(rs.getString("id_menu"));
				tempMyMenu.setMenuName(rs.getString("menu_name"));
				tempMyMenu.setMenuMemo(rs.getString("menu_memo"));
				list.add(tempMyMenu);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

}
