package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.PlantingPlan;

public interface PlantingPlanDAO {
	public boolean addPlantingPlan(String kiwifruitVariety, PlantingPlan plantingPlan);
	
	public boolean removePlantingPlan(String plantId);
	
	public boolean modifyPlantingPlan(PlantingPlan plantingPlan);
	
	public PlantingPlan findPlantingPlan(String plantId);
	public List<PlantingPlan> findPlantingPlan(PlantingPlan plantingPlan);
}
