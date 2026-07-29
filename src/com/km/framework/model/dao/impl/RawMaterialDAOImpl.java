package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.RawMaterialDAO;
import com.km.framework.model.entity.RawMaterial;
import com.km.framework.model.util.DBUtil;


public class RawMaterialDAOImpl implements RawMaterialDAO {

	@Override
	public boolean addRawMaterial(RawMaterial rawMaterial) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into raw_material(id_raw_material, raw_material_source, raw_material_variety) values('" 
				+ rawMaterial.getIdRawMaterial() + "','" 
				+ rawMaterial.getRawMaterialSource() + "','" 
				+ rawMaterial.getRawMaterialVariety() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeRawMaterial(String idRawMaterial) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from raw_material where id_raw_material = '" + idRawMaterial + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyRawMaterial(RawMaterial rawMaterial) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update raw_material set "
				+ "raw_material_source = '" + rawMaterial.getRawMaterialSource() + "', "
				+ "raw_material_variety = '" + rawMaterial.getRawMaterialVariety() + "' "
				+ "where id_raw_material = '" + rawMaterial.getIdRawMaterial() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public RawMaterial findRawMaterial(String idRawMaterial) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from raw_material where id_raw_material = '" + idRawMaterial + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				RawMaterial m = new RawMaterial();
				m.setIdRawMaterial(rs.getString("id_raw_material"));
				m.setRawMaterialSource(rs.getString("raw_material_source"));
				m.setRawMaterialVariety(rs.getString("raw_material_variety"));
				return m;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<RawMaterial> findRawMaterial(RawMaterial rawMaterial) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from raw_material where 1=1 ";
		if(rawMaterial.getIdRawMaterial()!=null && rawMaterial.getIdRawMaterial().length()>0) {
			sql += "and id_raw_material like '%"+rawMaterial.getIdRawMaterial()+"%' ";
		}
		List<RawMaterial> list = new ArrayList<>();
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				RawMaterial m = new RawMaterial();
				m.setIdRawMaterial(rs.getString("id_raw_material"));
				m.setRawMaterialSource(rs.getString("raw_material_source"));
				m.setRawMaterialVariety(rs.getString("raw_material_variety"));
				list.add(m);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}