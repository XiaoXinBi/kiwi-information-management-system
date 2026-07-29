package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.MisUserDAO;
import com.km.framework.model.entity.MisUser;
import com.km.framework.model.util.DBUtil;

public class MisUserDAOImpl implements MisUserDAO {

	@Override
	public boolean addMisUser(MisUser misUser) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into mis_user(id_user, user_name, user_pwd, user_memo, role_id) values('" + misUser.getUserId() + "', '" + misUser.getUserName() + "', '" + misUser.getUserPwd() + "', '" + misUser.getUserMemo() + "', '" + misUser.getRoleId() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean removeMisUser(String userId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from mis_user where id_user = '" + userId + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean modifyMisUser(MisUser misUser) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update mis_user set user_name = '" + misUser.getUserName() + "', user_pwd = '" + misUser.getUserPwd() + "', user_memo = '" + misUser.getUserMemo() + "', role_id = '" + misUser.getRoleId() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		return false;
	}

	@Override
	public MisUser findMisUser(String userId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from mis_user where id_user = '" + userId + "'";
		ResultSet rs = dbUtil.query(sql);
		try {
			while(rs.next()) {
				MisUser tempMisUser = new MisUser();
				tempMisUser.setUserId(rs.getString("id_user"));
				tempMisUser.setUserName(rs.getString("user_name"));
				tempMisUser.setUserPwd(rs.getString("user_pwd"));
				tempMisUser.setUserMemo(rs.getString("user_memo"));
				tempMisUser.setRoleId(rs.getString("role_id"));
				return tempMisUser;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			dbUtil.close();
		}
		return null;
	}

	@Override
	public MisUser findMisUser(String userId, String userPwd) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from mis_user where user_name = '" + userId + "' and user_pwd = '" + userPwd + "'";
		ResultSet rs = dbUtil.query(sql);
		try {
			while(rs.next()) {
				MisUser tempMisUser = new MisUser();
				tempMisUser.setUserId(rs.getString("id_user"));
				tempMisUser.setUserName(rs.getString("user_name"));
				tempMisUser.setUserPwd(rs.getString("user_pwd"));
				tempMisUser.setUserMemo(rs.getString("user_memo"));
				tempMisUser.setRoleId(rs.getString("role_id"));
				return tempMisUser;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			dbUtil.close();
		}
		return null;
	}

	@Override
	public List<MisUser> findMisUser(MisUser misUser) {
		DBUtil dbUtil = new DBUtil();
		String id = misUser.getUserId();
		String name = misUser.getUserName();
		String pass = misUser.getUserPwd();
		String memo = misUser.getUserMemo();
		String role = misUser.getRoleId();
		String sql = "select * from mis_user where 1 = 1";
		if(id != null && id.length() > 0) {
			sql += "and user_id like '%" + id + "%'";
		}
		if(name != null && name.length() > 0) {
			sql += "and user_name like '%" + name + "%'";
		}
		if(pass != null && pass.length() > 0) {
			sql += "and user_pwd like '%" + pass + "%'";
		}
		if(memo != null && memo.length() > 0) {
			sql += "and user_memo like '%" + memo + "%'";
		}
		if(role != null && role.length() > 0) {
			sql += "and role_id like '%" + role + "%'";
		}
		List<MisUser> list = new ArrayList<MisUser>();
		ResultSet rs = dbUtil.query(sql);
		try {
			while(rs.next()) {
				MisUser tempMisUser = new MisUser();
				tempMisUser.setUserId(rs.getString("id_user"));
				tempMisUser.setUserName(rs.getString("user_name"));
				tempMisUser.setUserPwd(rs.getString("user_pwd"));
				tempMisUser.setUserMemo(rs.getString("user_memo"));
				tempMisUser.setRoleId(rs.getString("roleId"));
				list.add(tempMisUser);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			dbUtil.close();
		}
		return list;
	}
}
