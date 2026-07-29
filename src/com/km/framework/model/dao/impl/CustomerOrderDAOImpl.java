package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.CustomerOrderDAO;
import com.km.framework.model.entity.CustomerOrder;
import com.km.framework.model.util.DBUtil;

public class CustomerOrderDAOImpl implements CustomerOrderDAO {

	@Override
	public boolean addCustomerOrder(CustomerOrder customerOrder) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into customer_order(id_order, kiwifruit_id, order_demand, order_delivery_time, order_quantity, order_status, info_id) values('" 
				+ customerOrder.getIdOrder() + "','" 
				+ customerOrder.getKiwifruitId() + "','" 
				+ customerOrder.getOrderDemand() + "','" 
				+ customerOrder.getOrderDeliveryTime() + "','" 
				+ customerOrder.getOrderQuantity() + "','" 
				+ customerOrder.getOrderStatus() + "','" 
				+ customerOrder.getInfoId() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeCustomerOrder(String idOrder) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from customer_order where id_order = '" + idOrder + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyCustomerOrder(CustomerOrder customerOrder) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update customer_order set "
				+ "kiwifruit_id = '" + customerOrder.getKiwifruitId() + "', "
				+ "order_demand = '" + customerOrder.getOrderDemand() + "', "
				+ "order_delivery_time = '" + customerOrder.getOrderDeliveryTime() + "', "
				+ "order_quantity = '" + customerOrder.getOrderQuantity() + "', "
				+ "order_status = '" + customerOrder.getOrderStatus() + "', "
				+ "info_id = '" + customerOrder.getInfoId() + "' "
				+ "where id_order = '" + customerOrder.getIdOrder() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public CustomerOrder findCustomerOrderByOrderId(String idOrder) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from customer_order where id_order = '" + idOrder + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				CustomerOrder order = new CustomerOrder();
				order.setIdOrder(rs.getString("id_order"));
				order.setKiwifruitId(rs.getString("kiwifruit_id"));
				order.setOrderDemand(rs.getString("order_demand"));
				order.setOrderDeliveryTime(rs.getString("order_delivery_time"));
				order.setOrderQuantity(rs.getString("order_quantity"));
				order.setOrderStatus(rs.getString("order_status"));
				order.setInfoId(rs.getString("info_id"));
				return order;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public CustomerOrder findCustomerOrderByInfoId(String infoId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from customer_order where info_id = '" + infoId + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				CustomerOrder order = new CustomerOrder();
				order.setIdOrder(rs.getString("id_order"));
				order.setKiwifruitId(rs.getString("kiwifruit_id"));
				order.setOrderDemand(rs.getString("order_demand"));
				order.setOrderDeliveryTime(rs.getString("order_delivery_time"));
				order.setOrderQuantity(rs.getString("order_quantity"));
				order.setOrderStatus(rs.getString("order_status"));
				order.setInfoId(rs.getString("info_id"));
				return order;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<CustomerOrder> findCustomerOrder(CustomerOrder customerOrder) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from customer_order where 1=1 ";
		if(customerOrder.getIdOrder()!=null && customerOrder.getIdOrder().length()>0) {
			sql += "and id_order like '%"+customerOrder.getIdOrder()+"%' ";
		}
		if(customerOrder.getInfoId()!=null && customerOrder.getInfoId().length()>0) {
			sql += "and info_id like '%"+customerOrder.getInfoId()+"%' ";
		}
		List<CustomerOrder> list = new ArrayList<>();
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				CustomerOrder order = new CustomerOrder();
				order.setIdOrder(rs.getString("id_order"));
				order.setKiwifruitId(rs.getString("kiwifruit_id"));
				order.setOrderDemand(rs.getString("order_demand"));
				order.setOrderDeliveryTime(rs.getString("order_delivery_time"));
				order.setOrderQuantity(rs.getString("order_quantity"));
				order.setOrderStatus(rs.getString("order_status"));
				order.setInfoId(rs.getString("info_id"));
				list.add(order);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}