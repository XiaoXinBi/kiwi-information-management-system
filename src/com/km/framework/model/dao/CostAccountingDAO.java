package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.CostAccounting;


public interface CostAccountingDAO {
	public boolean addCostAccounting(CostAccounting costAccounting);
	
	public boolean removeCostAccounting(String idCostRecord);
	
	public boolean modifyCostAccounting(CostAccounting costAccounting);
	
	public CostAccounting findCostAccounting(String idCostRecord);
	public List<CostAccounting> findCostAccounting(CostAccounting costAccounting);
}
