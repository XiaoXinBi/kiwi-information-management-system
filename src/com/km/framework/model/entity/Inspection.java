package com.km.framework.model.entity;

public class Inspection {
	private String idInspection = null;
	private String personId = null;
	private String inspectionTime = null;
	private String inspectionResult = null;
	private String inspectionReason = null;
	
	public Inspection() {
		// TODO Auto-generated constructor stub
	}

	public Inspection(String idInspection, String personId, String inspectionTime, String inspectionResult,
			String inspectionReason) {
		this.idInspection = idInspection;
		this.personId = personId;
		this.inspectionTime = inspectionTime;
		this.inspectionResult = inspectionResult;
		this.inspectionReason = inspectionReason;
	}

	public String getIdInspection() {
		return idInspection;
	}

	public void setIdInspection(String idInspection) {
		this.idInspection = idInspection;
	}

	public String getPersonId() {
		return personId;
	}

	public void setPersonId(String personId) {
		this.personId = personId;
	}

	public String getInspectionTime() {
		return inspectionTime;
	}

	public void setInspectionTime(String inspectionTime) {
		this.inspectionTime = inspectionTime;
	}

	public String getInspectionResult() {
		return inspectionResult;
	}

	public void setInspectionResult(String inspectionResult) {
		this.inspectionResult = inspectionResult;
	}

	public String getInspectionReason() {
		return inspectionReason;
	}

	public void setInspectionReason(String inspectionReason) {
		this.inspectionReason = inspectionReason;
	}

	@Override
	public String toString() {
		return "Inspection [idInspection=" + idInspection + ", personId=" + personId + ", inspectionTime="
				+ inspectionTime + ", inspectionResult=" + inspectionResult + ", inspectionReason=" + inspectionReason
				+ "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idInspection == null) ? 0 : idInspection.hashCode());
		result = prime * result + ((inspectionReason == null) ? 0 : inspectionReason.hashCode());
		result = prime * result + ((inspectionResult == null) ? 0 : inspectionResult.hashCode());
		result = prime * result + ((inspectionTime == null) ? 0 : inspectionTime.hashCode());
		result = prime * result + ((personId == null) ? 0 : personId.hashCode());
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
		Inspection other = (Inspection) obj;
		if (idInspection == null) {
			if (other.idInspection != null)
				return false;
		} else if (!idInspection.equals(other.idInspection))
			return false;
		if (inspectionReason == null) {
			if (other.inspectionReason != null)
				return false;
		} else if (!inspectionReason.equals(other.inspectionReason))
			return false;
		if (inspectionResult == null) {
			if (other.inspectionResult != null)
				return false;
		} else if (!inspectionResult.equals(other.inspectionResult))
			return false;
		if (inspectionTime == null) {
			if (other.inspectionTime != null)
				return false;
		} else if (!inspectionTime.equals(other.inspectionTime))
			return false;
		if (personId == null) {
			if (other.personId != null)
				return false;
		} else if (!personId.equals(other.personId))
			return false;
		return true;
	}
	
	
}
