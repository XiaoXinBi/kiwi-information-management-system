package com.km.framework.model.entity;

public class CostAccounting {
	private String idCostRecord = null;
	private String linkId = null;
	private String costBudget = null;
	
	public CostAccounting() {
		// TODO Auto-generated constructor stub
	}

	public CostAccounting(String idCostRecord, String linkId, String costBudget) {
		this.idCostRecord = idCostRecord;
		this.linkId = linkId;
		this.costBudget = costBudget;
	}

	public String getIdCostRecord() {
		return idCostRecord;
	}

	public void setIdCostRecord(String idCostRecord) {
		this.idCostRecord = idCostRecord;
	}

	public String getLinkId() {
		return linkId;
	}

	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}

	public String getCostBudget() {
		return costBudget;
	}

	public void setCostBudget(String costBudget) {
		this.costBudget = costBudget;
	}

	@Override
	public String toString() {
		return "CostAccounting [idCostRecord=" + idCostRecord + ", linkId=" + linkId + ", costBudget=" + costBudget
				+ "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((costBudget == null) ? 0 : costBudget.hashCode());
		result = prime * result + ((idCostRecord == null) ? 0 : idCostRecord.hashCode());
		result = prime * result + ((linkId == null) ? 0 : linkId.hashCode());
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
		CostAccounting other = (CostAccounting) obj;
		if (costBudget == null) {
			if (other.costBudget != null)
				return false;
		} else if (!costBudget.equals(other.costBudget))
			return false;
		if (idCostRecord == null) {
			if (other.idCostRecord != null)
				return false;
		} else if (!idCostRecord.equals(other.idCostRecord))
			return false;
		if (linkId == null) {
			if (other.linkId != null)
				return false;
		} else if (!linkId.equals(other.linkId))
			return false;
		return true;
	}
	
	
}