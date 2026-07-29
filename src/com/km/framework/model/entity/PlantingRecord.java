package com.km.framework.model.entity;

public class PlantingRecord {
	private String plantingRecordId = null;
	private String plantingRecordDate = null;
	private String kiwifruitId = null;
	private String landId = null;
	
	public PlantingRecord() {
		// TODO Auto-generated constructor stub
	}
	public PlantingRecord(String plantingRecordId, String plantingRecordDate, String kiwifruitId, String landId) {
		this.plantingRecordId = plantingRecordId;
		this.plantingRecordDate = plantingRecordDate;
		this.kiwifruitId = kiwifruitId;
		this.landId = landId;
	}
	
	public String getPlantingRecordId() {
		return plantingRecordId;
	}
	public void setPlantingRecordId(String plantingRecordId) {
		this.plantingRecordId = plantingRecordId;
	}
	public String getPlantingRecordDate() {
		return plantingRecordDate;
	}
	public void setPlantingRecordDate(String plantingRecordDate) {
		this.plantingRecordDate = plantingRecordDate;
	}
	public String getKiwifruitId() {
		return kiwifruitId;
	}
	public void setKiwifruitId(String kiwifruitId) {
		this.kiwifruitId = kiwifruitId;
	}
	public String getLandId() {
		return landId;
	}
	public void setLandId(String landId) {
		this.landId = landId;
	}
	
	@Override
	public String toString() {
		return "PlantingRecord [plantingRecordId=" + plantingRecordId + ", plantingRecordDate=" + plantingRecordDate
				+ ", kiwifruitId=" + kiwifruitId + ", landId=" + landId + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((kiwifruitId == null) ? 0 : kiwifruitId.hashCode());
		result = prime * result + ((landId == null) ? 0 : landId.hashCode());
		result = prime * result + ((plantingRecordDate == null) ? 0 : plantingRecordDate.hashCode());
		result = prime * result + ((plantingRecordId == null) ? 0 : plantingRecordId.hashCode());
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
		PlantingRecord other = (PlantingRecord) obj;
		if (kiwifruitId == null) {
			if (other.kiwifruitId != null)
				return false;
		} else if (!kiwifruitId.equals(other.kiwifruitId))
			return false;
		if (landId == null) {
			if (other.landId != null)
				return false;
		} else if (!landId.equals(other.landId))
			return false;
		if (plantingRecordDate == null) {
			if (other.plantingRecordDate != null)
				return false;
		} else if (!plantingRecordDate.equals(other.plantingRecordDate))
			return false;
		if (plantingRecordId == null) {
			if (other.plantingRecordId != null)
				return false;
		} else if (!plantingRecordId.equals(other.plantingRecordId))
			return false;
		return true;
	}
}
