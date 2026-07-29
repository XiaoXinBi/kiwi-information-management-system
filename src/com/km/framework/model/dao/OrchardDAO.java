package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.Land;
import com.km.framework.model.entity.Orchard;
import com.km.framework.model.entity.PlantingRecord;
import com.km.framework.model.entity.SpecialOrchard;

public interface OrchardDAO {
	public boolean addOrchard(Orchard orchard);
	public boolean addOrchard(Land land);
	public boolean addOrchard(String kiwifruitVariety, PlantingRecord plantingRecord);
	
	public boolean removeOrchard(String landId);
	
	public boolean modifyOrchard(Orchard orchard);
	public boolean modifyOrchard(Land land);

	public SpecialOrchard findOrchard(String orchardId, String landId, String plantingRecordDate, String kiwifruitVariety);
	public SpecialOrchard findOrchard();
	public List<SpecialOrchard> findOrchard(SpecialOrchard specialOrchard);
}
