package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.RawMaterial;

public interface RawMaterialDAO {
	public boolean addRawMaterial(RawMaterial rawMaterial);
	
	public boolean removeRawMaterial(String idRawMeterial);
	
	public boolean modifyRawMaterial(RawMaterial rawMaterial);
	
	public RawMaterial findRawMaterial(String idRawMeterial);
	public List<RawMaterial> findRawMaterial(RawMaterial rawMaterial);
}
