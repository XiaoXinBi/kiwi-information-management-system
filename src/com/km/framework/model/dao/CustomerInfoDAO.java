package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.CustomerInfo;

public interface CustomerInfoDAO {
	public boolean addCustomerInfo(CustomerInfo customerInfo);
	
	public boolean removeCustomerInfo(String idInfo);
	
	public boolean modifyCustomerInfo(CustomerInfo customerInfo);
	
	public CustomerInfo findCustomerInfoById(String idInfo);
	public CustomerInfo findCustomerInfoByTel(String infoTelephone);
	public List<CustomerInfo> findCustomerInfo(CustomerInfo customerInfo);
}
