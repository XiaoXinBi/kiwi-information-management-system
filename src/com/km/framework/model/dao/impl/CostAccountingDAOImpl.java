package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.CostAccountingDAO;
import com.km.framework.model.entity.CostAccounting;
import com.km.framework.model.util.DBUtil;

public class CostAccountingDAOImpl implements CostAccountingDAO {

	@Override
	public boolean addCostAccounting(CostAccounting costAccounting) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into cost_accounting(id_cost_record, link_id, cost_budget) values('" + costAccounting.getIdCostRecord() + "','" + costAccounting.getLinkId() + "','" + costAccounting.getCostBudget() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeCostAccounting(String idCostRecord) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from cost_accounting where id_cost_record = '" + idCostRecord + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyCostAccounting(CostAccounting costAccounting) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update cost_accounting set link_id = '" + costAccounting.getLinkId() + "', cost_budget = '" + costAccounting.getCostBudget() + "' where id_cost_record = '" + costAccounting.getIdCostRecord() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public CostAccounting findCostAccounting(String idCostRecord) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from cost_accounting where id_cost_record = '" + idCostRecord + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				CostAccounting costAccounting = new CostAccounting();
				costAccounting.setIdCostRecord(rs.getString("id_cost_record"));
				costAccounting.setLinkId(rs.getString("link_id"));
				costAccounting.setCostBudget(rs.getString("cost_budget"));
				return costAccounting;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<CostAccounting> findCostAccounting(CostAccounting costAccounting) {
		DBUtil dbUtil = new DBUtil();
		String idCostRecord = costAccounting.getIdCostRecord();
		String link_id = costAccounting.getLinkId();
		String cost_budget = costAccounting.getCostBudget();
		String sql = "select * from cost_accounting where 1 = 1 ";
		if(idCostRecord != null && idCostRecord.length() > 0) {
			sql += "and id_cost_record like '%" + idCostRecord + "%' ";
		}
		if(link_id != null && link_id.length() > 0) {
			sql += "and link_id like '%" + link_id + "%' ";
		}
		if(cost_budget != null && cost_budget.length() > 0) {
			sql += "and cost_budget like '%" + cost_budget + "%'";
		}
		List<CostAccounting> costAccountings = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			costAccountings = new ArrayList<>();
			while(rs.next()) {
				CostAccounting tempCostAccounting = new CostAccounting();
				tempCostAccounting.setIdCostRecord(rs.getString("id_cost_record"));
				tempCostAccounting.setLinkId(rs.getString("link_id"));
				tempCostAccounting.setCostBudget(rs.getString("cost_budget"));
				costAccountings.add(tempCostAccounting);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return costAccountings;
	}

}
