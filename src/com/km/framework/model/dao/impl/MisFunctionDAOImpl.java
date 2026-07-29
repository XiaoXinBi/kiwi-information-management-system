package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.MisFunctionDAO;
import com.km.framework.model.entity.MisFunction;
import com.km.framework.model.util.DBUtil;

public class MisFunctionDAOImpl implements MisFunctionDAO {

	@Override
	public List<MisFunction> findByMenuId(String menuId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from mis_function where menu_id = '" + menuId + "'";
		List<MisFunction> list = new ArrayList<MisFunction>();
		ResultSet rs = dbUtil.query(sql);
		try {
			while(rs.next()) {
				MisFunction tempFunction = new MisFunction();
				tempFunction.setFunctionId(rs.getString("id_function"));
				tempFunction.setFunctionName(rs.getString("function_name"));
				tempFunction.setFunctionClass(rs.getString("function_class"));
				tempFunction.setFunctionMemo(rs.getString("function_memo"));
				tempFunction.setMenuId(rs.getString("menu_id"));
				
				list.add(tempFunction);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			dbUtil.close();
		}
		return list;
	}

	@Override
	public List<MisFunction> findByMenuIdAndRoleId(String menuId, String roleId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from mis_function where menu_id = '" + menuId + "' and id_function in (select function_id from auth where role_id = '" + roleId + "')";
		List<MisFunction> list = new ArrayList<MisFunction>();
		ResultSet rs = dbUtil.query(sql);
		try {
			while(rs.next()) {
				MisFunction tempFunction = new MisFunction();
				tempFunction.setFunctionId(rs.getString("id_function"));
				tempFunction.setFunctionName(rs.getString("function_name"));
				tempFunction.setFunctionClass(rs.getString("function_class"));
				tempFunction.setFunctionMemo(rs.getString("function_memo"));
				tempFunction.setMenuId(rs.getString("menu_id"));
				
				list.add(tempFunction);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			dbUtil.close();
		}
		return list;
	}

	@Override
	public MisFunction findByMisFunctionId(String misFunctionId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from mis_function where id_function = '" + misFunctionId + "'";
		ResultSet rs = dbUtil.query(sql);
		try {
			while(rs.next()) {
				MisFunction tempFunction = new MisFunction();
				tempFunction.setFunctionId(rs.getString("id_function"));
				tempFunction.setFunctionName(rs.getString("function_name"));
				tempFunction.setFunctionClass(rs.getString("function_class"));
				tempFunction.setFunctionMemo(rs.getString("function_memo"));
				tempFunction.setMenuId(rs.getString("menu_id"));
				
				return tempFunction;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			dbUtil.close();
		}
		return null;
	}

}
