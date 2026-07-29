package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.TorderDAO;
import com.km.framework.model.entity.TransportOrder;
import com.km.framework.model.util.DBUtil;

public class TorderDAOImpl implements TorderDAO {

	@Override
	public boolean addTorder(TransportOrder transportOrder) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into transport_order(id_order, order_start_location, order_destination, order_transport_time, order_transport_progress, order_transport_cost, order_status) values('" + transportOrder.getOrderId() + "', '" + transportOrder.getOrderStartLocation() + "', '" + transportOrder.getOrderDestination() + "', '" + transportOrder.getOrderTransportTime() + "', '" + transportOrder.getOrderTransportProgress() + "', '" + transportOrder.getOrderTransportCost() + "', '" + transportOrder.getOrderStatus() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeTorder(String orderId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from transport_order where id_order = '" + orderId + "' and order_status = 'ÒÑÈ¡Ïû'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyTorder(TransportOrder transportOrder) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update transport_order set order_start_location = '" + transportOrder.getOrderStartLocation() + "', order_destination = '" + transportOrder.getOrderDestination() + "', order_transport_time = '" + transportOrder.getOrderTransportTime() + "', order_transport_progress = " + transportOrder.getOrderTransportProgress() + "', order_transport_cost = " + transportOrder.getOrderTransportCost() + "', order_status = " + transportOrder.getOrderStatus() + "' where id_order = '" + transportOrder.getOrderId() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public TransportOrder findTorder(String orderId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from transport_order where id_order = '" + orderId + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				TransportOrder tempTransportOrder = new TransportOrder();
				tempTransportOrder.setOrderId(rs.getString("id_order"));
				tempTransportOrder.setOrderStartLocation(rs.getString("order_start_location"));
				tempTransportOrder.setOrderDestination(rs.getString("order_destination"));
				tempTransportOrder.setOrderTransportTime(rs.getString("order_transport_time"));
				tempTransportOrder.setOrderTransportProgress(rs.getString("order_transport_progress"));
				tempTransportOrder.setOrderTransportCost(rs.getString("order_transport_cost"));
				tempTransportOrder.setOrderStatus(rs.getString("order_status"));
				return tempTransportOrder;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<TransportOrder> findTorder(TransportOrder transportOrder) {
		DBUtil dbUtil = new DBUtil();
		String id = transportOrder.getOrderId();
		String startLocation = transportOrder.getOrderStartLocation();
		String destination = transportOrder.getOrderDestination();
		String transportTime = transportOrder.getOrderTransportTime();
		String transportProgress = transportOrder.getOrderTransportProgress();
		String transportCost = transportOrder.getOrderTransportCost();
		String status = transportOrder.getOrderStatus();
		String sql = "select * from transport_order where 1 = 1 ";
		if(id != null && id.length() > 0) {
			sql += "and id_order like '%" + id + "%' ";
		}
		if(startLocation != null && startLocation.length() > 0) {
			sql += "and order_start_location like '%" + startLocation + "%' ";
		}
		if(destination != null && destination.length() > 0) {
			sql += "and order_destination like '%" + destination + "%'";
		}
		if(transportTime != null && transportTime.length() > 0) {
			sql += "and order_transport_time like '%" + transportTime + "%' ";
		}
		if(transportProgress != null && transportProgress.length() > 0) {
			sql += "and order_transport_progress like '%" + transportProgress + "%' ";
		}
		if(transportCost != null && transportCost.length() > 0) {
			sql += "and order_transport_cost like '%" + transportCost + "%' ";
		}
		if(status != null && status.length() > 0) {
			sql += "and order_status like '%" + status + "%' ";
		}
		List<TransportOrder> tempTransportOrderList = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			tempTransportOrderList = new ArrayList<>();
			while(rs.next()) {
				TransportOrder tempTransportOrder = new TransportOrder();
				tempTransportOrder.setOrderId(rs.getString("id_order"));
				tempTransportOrder.setOrderStartLocation(rs.getString("order_start_location"));
				tempTransportOrder.setOrderDestination(rs.getString("order_destination"));
				tempTransportOrder.setOrderTransportTime(rs.getString("order_transport_time"));
				tempTransportOrder.setOrderTransportProgress(rs.getString("order_transport_progress"));
				tempTransportOrder.setOrderTransportCost(rs.getString("order_transport_cost"));
				tempTransportOrder.setOrderStatus(rs.getString("order_status"));
				tempTransportOrderList.add(tempTransportOrder);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return tempTransportOrderList;
	}

}
