package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.ProcessingBatchDAO;
import com.km.framework.model.entity.ProcessingBatch;
import com.km.framework.model.util.DBUtil;

public class ProcessingBatchDAOImpl implements ProcessingBatchDAO {

	@Override
	public boolean addProcessingBatch(ProcessingBatch processingBatch) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into processing_batch(id_batch, raw_material_id, batch_processing_time, person_id, inspection_id, batch_processing_progress, batch_processing_status) values('" 
				+ processingBatch.getIdBatch() + "','" 
				+ processingBatch.getRawMaterialId() + "','" 
				+ processingBatch.getBatchProcessingTime() + "','" 
				+ processingBatch.getPersonId() + "','" 
				+ processingBatch.getInspectionId() + "','" 
				+ processingBatch.getBatchProcessingProgress() + "','" 
				+ processingBatch.getBatchProcessingStatus() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeProcessingBatch(String idBatch) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from processing_batch where id_batch = '" + idBatch + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyProcessingBatch(ProcessingBatch processingBatch) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update processing_batch set "
				+ "raw_material_id = '" + processingBatch.getRawMaterialId() + "', "
				+ "batch_processing_time = '" + processingBatch.getBatchProcessingTime() + "', "
				+ "person_id = '" + processingBatch.getPersonId() + "', "
				+ "inspection_id = '" + processingBatch.getInspectionId() + "', "
				+ "batch_processing_progress = '" + processingBatch.getBatchProcessingProgress() + "', "
				+ "batch_processing_status = '" + processingBatch.getBatchProcessingStatus() + "' "
				+ "where id_batch = '" + processingBatch.getIdBatch() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public ProcessingBatch findProcessingBatchByBatch(String idBatch) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from processing_batch where id_batch = '" + idBatch + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				ProcessingBatch b = new ProcessingBatch();
				b.setIdBatch(rs.getString("id_batch"));
				b.setRawMaterialId(rs.getString("raw_material_id"));
				b.setBatchProcessingTime(rs.getString("batch_processing_time"));
				b.setPersonId(rs.getString("person_id"));
				b.setInspectionId(rs.getString("inspection_id"));
				b.setBatchProcessingProgress(rs.getString("batch_processing_progress"));
				b.setBatchProcessingStatus(rs.getString("batch_processing_status"));
				return b;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public ProcessingBatch findProcessingBatchByRawMateria(String rawMaterialId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from processing_batch where raw_material_id = '" + rawMaterialId + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				ProcessingBatch b = new ProcessingBatch();
				b.setIdBatch(rs.getString("id_batch"));
				b.setRawMaterialId(rs.getString("raw_material_id"));
				b.setBatchProcessingTime(rs.getString("batch_processing_time"));
				b.setPersonId(rs.getString("person_id"));
				b.setInspectionId(rs.getString("inspection_id"));
				b.setBatchProcessingProgress(rs.getString("batch_processing_progress"));
				b.setBatchProcessingStatus(rs.getString("batch_processing_status"));
				return b;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<ProcessingBatch> findMisUser(ProcessingBatch processingBatch) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from processing_batch where 1=1 ";
		if(processingBatch.getIdBatch()!=null && processingBatch.getIdBatch().length()>0) {
			sql += "and id_batch like '%"+processingBatch.getIdBatch()+"%' ";
		}
		List<ProcessingBatch> list = new ArrayList<>();
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				ProcessingBatch b = new ProcessingBatch();
				b.setIdBatch(rs.getString("id_batch"));
				b.setRawMaterialId(rs.getString("raw_material_id"));
				b.setBatchProcessingTime(rs.getString("batch_processing_time"));
				b.setPersonId(rs.getString("person_id"));
				b.setInspectionId(rs.getString("inspection_id"));
				b.setBatchProcessingProgress(rs.getString("batch_processing_progress"));
				b.setBatchProcessingStatus(rs.getString("batch_processing_status"));
				list.add(b);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}