package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.ProcessingBatch;

public interface ProcessingBatchDAO {
	public boolean addProcessingBatch(ProcessingBatch processingBatch);
	
	public boolean removeProcessingBatch(String idBatch);
	
	public boolean modifyProcessingBatch(ProcessingBatch processingBatch);
	
	public ProcessingBatch findProcessingBatchByBatch(String idBatch);                     //按加工批次Id查找
	public ProcessingBatch findProcessingBatchByRawMateria(String rawMaterialId);          //按原料Id查找
	public List<ProcessingBatch> findMisUser(ProcessingBatch processingBatch);
}
