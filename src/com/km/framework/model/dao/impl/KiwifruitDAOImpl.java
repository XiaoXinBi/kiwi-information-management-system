package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.KiwifruitDAO;
import com.km.framework.model.entity.Kiwifruit;
import com.km.framework.model.util.DBUtil;

public class KiwifruitDAOImpl implements KiwifruitDAO {

	@Override
	public boolean addKiwifruit(Kiwifruit kiwifruit) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into kiwifruit(id_kiwifruit, kiwifruit_variety, kiwifruit_price) values('" + kiwifruit.getKiwifruitId() + "', '" + kiwifruit.getKiwifruitVariety() + "', '" + kiwifruit.getKiwifruitPrice() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeKiwifruit(String kiwifruitId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from kiwifruit where id_kiwifruit = '" + kiwifruitId + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyKiwifruit(Kiwifruit kiwifruit) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update kiwifruit set kiwifruit_variety = '" + kiwifruit.getKiwifruitVariety() + "', kiwifruit_price = '" + kiwifruit.getKiwifruitPrice() + "' where id_kiwifruit = '" + kiwifruit.getKiwifruitId() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public Kiwifruit findKiwifruit(String kiwifruitId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from kiwifruit where id_kiwifruit = '" + kiwifruitId + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Kiwifruit temporgType = new Kiwifruit();
				temporgType.setKiwifruitId(rs.getString("id_kiwifruit"));
				temporgType.setKiwifruitVariety(rs.getString("kiwifruit_variety"));
				temporgType.setKiwifruitPrice(rs.getString("kiwifruit_price"));
				return temporgType;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Kiwifruit> findKiwifruit(Kiwifruit kiwifruit) {
		DBUtil dbUtil = new DBUtil();
		String id = kiwifruit.getKiwifruitId();
		String variety = kiwifruit.getKiwifruitVariety();
		String price = kiwifruit.getKiwifruitPrice();
		String sql = "select * from kiwifruit where 1 = 1 ";
		if(id != null && id.length() > 0) {
			sql += "and id_kiwifruit like '%" + id + "%' ";
		}
		if(variety != null && variety.length() > 0) {
			sql += "and kiwifruit_variety like '%" + variety + "%' ";
		}
		if(price != null && price.length() > 0) {
			sql += "and kiwifruit_price like '%" + price + "%'";
		}
		System.out.println(sql);
		List<Kiwifruit> tempKiwifruitList = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			tempKiwifruitList = new ArrayList<>();
			while(rs.next()) {
				Kiwifruit temporgType = new Kiwifruit();
				temporgType.setKiwifruitId(rs.getString("id_kiwifruit"));
				temporgType.setKiwifruitVariety(rs.getString("kiwifruit_variety"));
				temporgType.setKiwifruitPrice(rs.getString("kiwifruit_price"));
				tempKiwifruitList.add(temporgType);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return tempKiwifruitList;
	}

}
