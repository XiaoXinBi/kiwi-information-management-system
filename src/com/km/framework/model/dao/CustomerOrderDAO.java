package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.CustomerOrder;

public interface CustomerOrderDAO {
	public boolean addCustomerOrder(CustomerOrder customerOrder);
	
	public boolean removeCustomerOrder(String idOrder);
	
	public boolean modifyCustomerOrder(CustomerOrder customerOrder);
	
	public CustomerOrder findCustomerOrderByOrderId(String idOrder);    //使用订单编号查询
	public CustomerOrder findCustomerOrderByInfoId(String infoId);      //使用客户编号查询
	public List<CustomerOrder> findCustomerOrder(CustomerOrder customerOrder);
}
