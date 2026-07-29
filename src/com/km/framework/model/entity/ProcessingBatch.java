package com.km.framework.model.entity;

public class ProcessingBatch {
	private String idBatch = null;
	private String rawMaterialId = null;
	private String batchProcessingTime = null;
	private String personId = null;
	private String inspectionId = null;
	private String batchProcessingProgress = null;
	private String batchProcessingStatus = null;
	
	public ProcessingBatch() {
		// TODO Auto-generated constructor stub
	}

	public ProcessingBatch(String idBatch, String rawMaterialId, String batchProcessingTime, String personId,
			String inspectionId, String batchProcessingProgress, String batchProcessingStatus) {
		this.idBatch = idBatch;
		this.rawMaterialId = rawMaterialId;
		this.batchProcessingTime = batchProcessingTime;
		this.personId = personId;
		this.inspectionId = inspectionId;
		this.batchProcessingProgress = batchProcessingProgress;
		this.batchProcessingStatus = batchProcessingStatus;
	}

	public String getIdBatch() {
		return idBatch;
	}

	public void setIdBatch(String idBatch) {
		this.idBatch = idBatch;
	}

	public String getRawMaterialId() {
		return rawMaterialId;
	}

	public void setRawMaterialId(String rawMaterialId) {
		this.rawMaterialId = rawMaterialId;
	}

	public String getBatchProcessingTime() {
		return batchProcessingTime;
	}

	public void setBatchProcessingTime(String batchProcessingTime) {
		this.batchProcessingTime = batchProcessingTime;
	}

	public String getPersonId() {
		return personId;
	}

	public void setPersonId(String personId) {
		this.personId = personId;
	}

	public String getInspectionId() {
		return inspectionId;
	}

	public void setInspectionId(String inspectionId) {
		this.inspectionId = inspectionId;
	}

	public String getBatchProcessingProgress() {
		return batchProcessingProgress;
	}

	public void setBatchProcessingProgress(String batchProcessingProgress) {
		this.batchProcessingProgress = batchProcessingProgress;
	}

	public String getBatchProcessingStatus() {
		return batchProcessingStatus;
	}

	public void setBatchProcessingStatus(String batchProcessingStatus) {
		this.batchProcessingStatus = batchProcessingStatus;
	}

	@Override
	public String toString() {
		return "ProcessingBatch [idBatch=" + idBatch + ", rawMaterialId=" + rawMaterialId + ", batchProcessingTime="
				+ batchProcessingTime + ", personId=" + personId + ", inspectionId=" + inspectionId
				+ ", batchProcessingProgress=" + batchProcessingProgress + ", batchProcessingStatus="
				+ batchProcessingStatus + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((batchProcessingProgress == null) ? 0 : batchProcessingProgress.hashCode());
		result = prime * result + ((batchProcessingStatus == null) ? 0 : batchProcessingStatus.hashCode());
		result = prime * result + ((batchProcessingTime == null) ? 0 : batchProcessingTime.hashCode());
		result = prime * result + ((idBatch == null) ? 0 : idBatch.hashCode());
		result = prime * result + ((inspectionId == null) ? 0 : inspectionId.hashCode());
		result = prime * result + ((personId == null) ? 0 : personId.hashCode());
		result = prime * result + ((rawMaterialId == null) ? 0 : rawMaterialId.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProcessingBatch other = (ProcessingBatch) obj;
		if (batchProcessingProgress == null) {
			if (other.batchProcessingProgress != null)
				return false;
		} else if (!batchProcessingProgress.equals(other.batchProcessingProgress))
			return false;
		if (batchProcessingStatus == null) {
			if (other.batchProcessingStatus != null)
				return false;
		} else if (!batchProcessingStatus.equals(other.batchProcessingStatus))
			return false;
		if (batchProcessingTime == null) {
			if (other.batchProcessingTime != null)
				return false;
		} else if (!batchProcessingTime.equals(other.batchProcessingTime))
			return false;
		if (idBatch == null) {
			if (other.idBatch != null)
				return false;
		} else if (!idBatch.equals(other.idBatch))
			return false;
		if (inspectionId == null) {
			if (other.inspectionId != null)
				return false;
		} else if (!inspectionId.equals(other.inspectionId))
			return false;
		if (personId == null) {
			if (other.personId != null)
				return false;
		} else if (!personId.equals(other.personId))
			return false;
		if (rawMaterialId == null) {
			if (other.rawMaterialId != null)
				return false;
		} else if (!rawMaterialId.equals(other.rawMaterialId))
			return false;
		return true;
	}
	
	
}
