package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.Inspection;

public interface InspectionDAO {
	public boolean addInspection(Inspection inspection);
	
	public boolean removeInspection(String idInspection);
	
	public boolean modifyInspection(Inspection inspection);
	
	public Inspection findCustomerInfoByInspectionId(String idInspection);    //使用质检报告编号查询
	public List<Inspection> findInspection(Inspection inspection);
}
