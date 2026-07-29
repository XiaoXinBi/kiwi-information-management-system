package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.TransportOrder;

public interface TorderDAO {
	public boolean addTorder(TransportOrder transportOrder);
	
	public boolean removeTorder(String orderId);
	
	public boolean modifyTorder(TransportOrder transportOrder);
	
	public TransportOrder findTorder(String orderId);
	public List<TransportOrder> findTorder(TransportOrder transportOrder);
}
