package com.km.framework.model.entity;

public class Aor {
	private String aorId = null;
	private String aorOperation = null;
	private String aorOperationTime = null;
	private String aorOperationEvaluation = null;
	private String aorStatus = null;
	
	public Aor() {
		// TODO Auto-generated constructor stub
	}
	public Aor(String aorId, String aorOperation, String aorOperationTime, String aorOperationEvaluation,
			String aorStatus) {
		this.aorId = aorId;
		this.aorOperation = aorOperation;
		this.aorOperationTime = aorOperationTime;
		this.aorOperationEvaluation = aorOperationEvaluation;
		this.aorStatus = aorStatus;
	}
	
	public String getAorId() {
		return aorId;
	}
	public void setAorId(String aorId) {
		this.aorId = aorId;
	}
	public String getAorOperation() {
		return aorOperation;
	}
	public void setAorOperation(String aorOperation) {
		this.aorOperation = aorOperation;
	}
	public String getAorOperationTime() {
		return aorOperationTime;
	}
	public void setAorOperationTime(String aorOperationTime) {
		this.aorOperationTime = aorOperationTime;
	}
	public String getAorOperationEvaluation() {
		return aorOperationEvaluation;
	}
	public void setAorOperationEvaluation(String aorOperationEvaluation) {
		this.aorOperationEvaluation = aorOperationEvaluation;
	}
	public String getAorStatus() {
		return aorStatus;
	}
	public void setAorStatus(String aorStatus) {
		this.aorStatus = aorStatus;
	}
	
	@Override
	public String toString() {
		return "Aor [aorId=" + aorId + ", aorOperation=" + aorOperation + ", aorOperationTime=" + aorOperationTime
				+ ", aorOperationEvaluation=" + aorOperationEvaluation + ", aorStatus=" + aorStatus + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((aorId == null) ? 0 : aorId.hashCode());
		result = prime * result + ((aorOperation == null) ? 0 : aorOperation.hashCode());
		result = prime * result + ((aorOperationEvaluation == null) ? 0 : aorOperationEvaluation.hashCode());
		result = prime * result + ((aorOperationTime == null) ? 0 : aorOperationTime.hashCode());
		result = prime * result + ((aorStatus == null) ? 0 : aorStatus.hashCode());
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
		Aor other = (Aor) obj;
		if (aorId == null) {
			if (other.aorId != null)
				return false;
		} else if (!aorId.equals(other.aorId))
			return false;
		if (aorOperation == null) {
			if (other.aorOperation != null)
				return false;
		} else if (!aorOperation.equals(other.aorOperation))
			return false;
		if (aorOperationEvaluation == null) {
			if (other.aorOperationEvaluation != null)
				return false;
		} else if (!aorOperationEvaluation.equals(other.aorOperationEvaluation))
			return false;
		if (aorOperationTime == null) {
			if (other.aorOperationTime != null)
				return false;
		} else if (!aorOperationTime.equals(other.aorOperationTime))
			return false;
		if (aorStatus == null) {
			if (other.aorStatus != null)
				return false;
		} else if (!aorStatus.equals(other.aorStatus))
			return false;
		return true;
	}
}
