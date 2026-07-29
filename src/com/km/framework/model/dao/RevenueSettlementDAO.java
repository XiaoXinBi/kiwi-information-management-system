package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.RevenueSettlement;

public interface RevenueSettlementDAO {
	public boolean addRevenueSettlement(RevenueSettlement revenueSettlement);
	
	public boolean removeRevenueSettlement(String idProduct);
	
	public boolean modifyRevenueSettlement(RevenueSettlement revenueSettlement);
	
	public RevenueSettlement findRevenueSettlementById(String idRevenueSettlement);    //使用收益结算记录编号查询
	public RevenueSettlement findRevenueSettlementByOrderId(String orderId);           //使用订单编号查询
	public List<RevenueSettlement> findRevenueSettlement(RevenueSettlement revenueSettlement);
}
