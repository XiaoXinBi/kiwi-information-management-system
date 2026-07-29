package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.RevenueSettlementDAO;
import com.km.framework.model.entity.RevenueSettlement;
import com.km.framework.model.util.DBUtil;

public class RevenueSettlementDAOImpl implements RevenueSettlementDAO {

	@Override
	public boolean addRevenueSettlement(RevenueSettlement revenueSettlement) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into revenue_settlement(id_revenue_settlement, order_id, revenue_amount, revenue_record_status) values('" 
				+ revenueSettlement.getIdRevenueSettlement() + "','" 
				+ revenueSettlement.getOrderId() + "','" 
				+ revenueSettlement.getRevenueAmount() + "','" 
				+ revenueSettlement.getRevenueRecordStatus() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeRevenueSettlement(String idRevenueSettlement) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from revenue_settlement where id_revenue_settlement = '" + idRevenueSettlement + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyRevenueSettlement(RevenueSettlement revenueSettlement) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update revenue_settlement set "
				+ "order_id = '" + revenueSettlement.getOrderId() + "', "
				+ "revenue_amount = '" + revenueSettlement.getRevenueAmount() + "', "
				+ "revenue_record_status = '" + revenueSettlement.getRevenueRecordStatus() + "' "
				+ "where id_revenue_settlement = '" + revenueSettlement.getIdRevenueSettlement() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public RevenueSettlement findRevenueSettlementById(String idRevenueSettlement) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from revenue_settlement where id_revenue_settlement = '" + idRevenueSettlement + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				RevenueSettlement r = new RevenueSettlement();
				r.setIdRevenueSettlement(rs.getString("id_revenue_settlement"));
				r.setOrderId(rs.getString("order_id"));
				r.setRevenueAmount(rs.getString("revenue_amount"));
				r.setRevenueRecordStatus(rs.getString("revenue_record_status"));
				return r;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public RevenueSettlement findRevenueSettlementByOrderId(String orderId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from revenue_settlement where order_id = '" + orderId + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				RevenueSettlement r = new RevenueSettlement();
				r.setIdRevenueSettlement(rs.getString("id_revenue_settlement"));
				r.setOrderId(rs.getString("order_id"));
				r.setRevenueAmount(rs.getString("revenue_amount"));
				r.setRevenueRecordStatus(rs.getString("revenue_record_status"));
				return r;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<RevenueSettlement> findRevenueSettlement(RevenueSettlement revenueSettlement) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from revenue_settlement where 1=1 ";
		if(revenueSettlement.getIdRevenueSettlement()!=null && revenueSettlement.getIdRevenueSettlement().length()>0) {
			sql += "and id_revenue_settlement like '%"+revenueSettlement.getIdRevenueSettlement()+"%' ";
		}
		List<RevenueSettlement> list = new ArrayList<>();
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				RevenueSettlement r = new RevenueSettlement();
				r.setIdRevenueSettlement(rs.getString("id_revenue_settlement"));
				r.setOrderId(rs.getString("order_id"));
				r.setRevenueAmount(rs.getString("revenue_amount"));
				r.setRevenueRecordStatus(rs.getString("revenue_record_status"));
				list.add(r);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}