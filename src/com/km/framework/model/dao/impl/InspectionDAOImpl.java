package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.InspectionDAO;
import com.km.framework.model.entity.Inspection;
import com.km.framework.model.util.DBUtil;

public class InspectionDAOImpl implements InspectionDAO {

	@Override
	public boolean addInspection(Inspection inspection) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into inspection(id_inspection, person_id, inspection_time, inspection_result, inspection_reason) values('" 
				+ inspection.getIdInspection() + "','" 
				+ inspection.getPersonId() + "','" 
				+ inspection.getInspectionTime() + "','" 
				+ inspection.getInspectionResult() + "','" 
				+ inspection.getInspectionReason() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeInspection(String idInspection) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from inspection where id_inspection = '" + idInspection + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyInspection(Inspection inspection) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update inspection set "
				+ "person_id = '" + inspection.getPersonId() + "', "
				+ "inspection_time = '" + inspection.getInspectionTime() + "', "
				+ "inspection_result = '" + inspection.getInspectionResult() + "', "
				+ "inspection_reason = '" + inspection.getInspectionReason() + "' "
				+ "where id_inspection = '" + inspection.getIdInspection() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public Inspection findCustomerInfoByInspectionId(String idInspection) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from inspection where id_inspection = '" + idInspection + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Inspection ins = new Inspection();
				ins.setIdInspection(rs.getString("id_inspection"));
				ins.setPersonId(rs.getString("person_id"));
				ins.setInspectionTime(rs.getString("inspection_time"));
				ins.setInspectionResult(rs.getString("inspection_result"));
				ins.setInspectionReason(rs.getString("inspection_reason"));
				return ins;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Inspection> findInspection(Inspection inspection) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from inspection where 1=1 ";
		if(inspection.getIdInspection()!=null && inspection.getIdInspection().length()>0) {
			sql += "and id_inspection like '%"+inspection.getIdInspection()+"%' ";
		}
		List<Inspection> list = new ArrayList<>();
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Inspection ins = new Inspection();
				ins.setIdInspection(rs.getString("id_inspection"));
				ins.setPersonId(rs.getString("person_id"));
				ins.setInspectionTime(rs.getString("inspection_time"));
				ins.setInspectionResult(rs.getString("inspection_result"));
				ins.setInspectionReason(rs.getString("inspection_reason"));
				list.add(ins);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}