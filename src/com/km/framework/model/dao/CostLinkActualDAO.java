package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.CostLinkActual;

public interface CostLinkActualDAO {
	public boolean addCostLinkActual(CostLinkActual costLinkActual);
	
	public boolean removeCostLinkActual(String idLink);
	
	public boolean modifyCostLinkActual(CostLinkActual costLinkActual);
	
	public CostLinkActual findCostLinkActual(String idLink);
	public List<CostLinkActual> findCostLinkActual(CostLinkActual costLinkActual);
}
