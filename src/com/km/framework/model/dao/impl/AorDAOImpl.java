package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.AorDAO;
import com.km.framework.model.entity.Aor;
import com.km.framework.model.util.DBUtil;

public class AorDAOImpl implements AorDAO {

	@Override
	public boolean addAor(Aor aor) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into aor(id_aor, aor_operation, aor_operation_time, aor_operation_evaluation, aor_status) values('" + aor.getAorId() + "', '" + aor.getAorOperation() + "', '" + aor.getAorOperationTime() + "', '" + aor.getAorOperationEvaluation() + "', '" + aor.getAorStatus() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeAor(String aorId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from aor where id_plant = '" + aorId + "' and aor_status = '´íÎó'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyAor(Aor aor) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update aor set aor_operation = '" + aor.getAorOperation() + "', aor_operation_time = '" + aor.getAorOperationTime() + "', aor_operation_evaluation = '" + aor.getAorOperationEvaluation() + "', aor_status = '" + aor.getAorStatus() + "' where id_aor = '" + aor.getAorId() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public Aor findAor(String aorId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from aor where id_aor = '" + aorId + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Aor tempAor = new Aor();
				tempAor.setAorId(rs.getString("id_aor"));
				tempAor.setAorOperation(rs.getString("aor_operation"));
				tempAor.setAorOperationTime("aor_operation_time");
				tempAor.setAorOperationEvaluation(rs.getString("aor_operation_evaluation"));
				tempAor.setAorStatus(rs.getString("aor_status"));
				return tempAor;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Aor> findAor(Aor aor) {
		DBUtil dbUtil = new DBUtil();
		String id = aor.getAorId();
		String operation = aor.getAorOperation();
		String operationTime = aor.getAorOperationTime();
		String operationEvaluation = aor.getAorOperationEvaluation();
		String status = aor.getAorStatus();
		String sql = "select * from aor where 1 = 1 ";
		if(id != null && id.length() > 0) {
			sql += "and id_aor like '%" + id + "%' ";
		}
		if(operation != null && operation.length() > 0) {
			sql += "and aor_operation like '%" + operation + "%' ";
		}
		if(operationTime != null && operationTime.length() > 0) {
			sql += "and aor_operation_time like '%" + operationTime + "%'";
		}
		if(operationEvaluation != null && operationEvaluation.length() > 0) {
			sql += "and aor_operation_evaluation like '%" + operationEvaluation + "%' ";
		}
		if(status != null && status.length() > 0) {
			sql += "and aor_status like '%" + status + "%' ";
		}
		List<Aor> tempAorList = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			tempAorList = new ArrayList<>();
			while(rs.next()) {
				Aor tempAor = new Aor();
				tempAor.setAorId(rs.getString("id_aor"));
				tempAor.setAorOperation(rs.getString("aor_operation"));
				tempAor.setAorOperationTime(rs.getString("aor_operation_time"));
				tempAor.setAorOperationEvaluation(rs.getString("aor_operation_evaluation"));
				tempAor.setAorStatus(rs.getString("aor_status"));
				tempAorList.add(tempAor);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return tempAorList;
	}

}
