package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.CustomerInfoDAO;
import com.km.framework.model.entity.CustomerInfo;
import com.km.framework.model.util.DBUtil;

public class CustomerInfoDAOImpl implements CustomerInfoDAO {

	@Override
	public boolean addCustomerInfo(CustomerInfo customerInfo) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into customer_info(id_info, info_telephone) values('" + customerInfo.getIdInfo() + "','" + customerInfo.getInfoTelephone() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeCustomerInfo(String idInfo) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from customer_info where id_info = '" + idInfo + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyCustomerInfo(CustomerInfo customerInfo) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update customer_info set info_telephone = '" + customerInfo.getInfoTelephone() + "' where id_info = '" + customerInfo.getIdInfo() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public CustomerInfo findCustomerInfoById(String idInfo) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from customer_info where id_info = '" + idInfo + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				CustomerInfo customerInfo = new CustomerInfo();
				customerInfo.setIdInfo(rs.getString("id_info"));
				customerInfo.setInfoTelephone(rs.getString("info_telephone"));
				return customerInfo;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public CustomerInfo findCustomerInfoByTel(String infoTelephone) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from customer_info where info_telephone = '" + infoTelephone + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				CustomerInfo customerInfo = new CustomerInfo();
				customerInfo.setIdInfo(rs.getString("id_info"));
				customerInfo.setInfoTelephone(rs.getString("info_telephone"));
				return customerInfo;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<CustomerInfo> findCustomerInfo(CustomerInfo customerInfo) {
		DBUtil dbUtil = new DBUtil();
		String idInfo = customerInfo.getIdInfo();
		String infoTelephone = customerInfo.getInfoTelephone();
		
		String sql = "select * from customer_info where 1 = 1 ";
		if(idInfo != null && idInfo.length() > 0) {
			sql += "and id_info like '%" + idInfo + "%' ";
		}
		if(infoTelephone != null && infoTelephone.length() > 0) {
			sql += "and info_telephone like '%" + infoTelephone + "%' ";
		}
		
		List<CustomerInfo> list = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			list = new ArrayList<>();
			while(rs.next()) {
				CustomerInfo temp = new CustomerInfo();
				temp.setIdInfo(rs.getString("id_info"));
				temp.setInfoTelephone(rs.getString("info_telephone"));
				list.add(temp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}