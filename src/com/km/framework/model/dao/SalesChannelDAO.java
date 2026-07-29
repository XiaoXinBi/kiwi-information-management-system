package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.SalesChannel;

public interface SalesChannelDAO {
	public boolean addSalesChannel(SalesChannel salesChannel);
	
	public boolean removeSalesChannel(String idChannel);
	
	public boolean modifySalesChannel(SalesChannel salesChannel);
	
	public SalesChannel findSalesChannel(String idChannel);
	public List<SalesChannel> findSalesChannel(SalesChannel salesChannel);
}
