package com.km.framework.model.entity;

public class PlantingPlan {
	private String plantId = null;
	private String kiwifruitId = null;
	private String plantDensity = null;
	private String plantYield = null;
	private String plantAcultivar = null;
	private String plantAdensity = null;
	private String plantAyield = null;
	private String plantTime = null;
	private String plantStatus = null;
	private String kiwifruitVariety = null;
	
	public PlantingPlan() {
		// TODO Auto-generated constructor stub
	}
	public PlantingPlan(String plantId, String plantAcultivar, String plantTime, String plantStatus,
			String kiwifruitVariety) {
		this.plantId = plantId;
		this.plantAcultivar = plantAcultivar;
		this.plantTime = plantTime;
		this.plantStatus = plantStatus;
		this.kiwifruitVariety = kiwifruitVariety;
	}
	public PlantingPlan(String plantId, String plantDensity, String plantYield, String plantAcultivar, 
			String plantAdensity, String plantAyield, String plantTime, String plantStatus,
			String kiwifruitVariety) {
		this.plantId = plantId;
		this.plantDensity = plantDensity;
		this.plantYield = plantYield;
		this.plantAcultivar = plantAcultivar;
		this.plantAdensity = plantAdensity;
		this.plantAyield = plantAyield;
		this.plantTime = plantTime;
		this.plantStatus = plantStatus;
		this.kiwifruitVariety = kiwifruitVariety;
	}
	public PlantingPlan(String plantId, String kiwifruitId, String plantDensity, String plantYield,
			String plantAcultivar, String plantAdensity, String plantAyield, String plantTime, String plantStatus,
			String kiwifruitVariety) {
		this.plantId = plantId;
		this.kiwifruitId = kiwifruitId;
		this.plantDensity = plantDensity;
		this.plantYield = plantYield;
		this.plantAcultivar = plantAcultivar;
		this.plantAdensity = plantAdensity;
		this.plantAyield = plantAyield;
		this.plantTime = plantTime;
		this.plantStatus = plantStatus;
		this.kiwifruitVariety = kiwifruitVariety;
	}
	
	public String getPlantId() {
		return plantId;
	}
	public void setPlantId(String plantId) {
		this.plantId = plantId;
	}
	public String getKiwifruitId() {
		return kiwifruitId;
	}
	public void setKiwifruitId(String kiwifruitId) {
		this.kiwifruitId = kiwifruitId;
	}
	public String getPlantDensity() {
		return plantDensity;
	}
	public void setPlantDensity(String plantDensity) {
		this.plantDensity = plantDensity;
	}
	public String getPlantYield() {
		return plantYield;
	}
	public void setPlantYield(String plantYield) {
		this.plantYield = plantYield;
	}
	public String getPlantAcultivar() {
		return plantAcultivar;
	}
	public void setPlantAcultivar(String plantAcultivar) {
		this.plantAcultivar = plantAcultivar;
	}
	public String getPlantAdensity() {
		return plantAdensity;
	}
	public void setPlantAdensity(String plantAdensity) {
		this.plantAdensity = plantAdensity;
	}
	public String getPlantAyield() {
		return plantAyield;
	}
	public void setPlantAyield(String plantAyield) {
		this.plantAyield = plantAyield;
	}
	public String getPlantTime() {
		return plantTime;
	}
	public void setPlantTime(String plantTime) {
		this.plantTime = plantTime;
	}
	public String getPlantStatus() {
		return plantStatus;
	}
	public void setPlantStatus(String plantStatus) {
		this.plantStatus = plantStatus;
	}
	public String getKiwifruitVariety() {
		return kiwifruitVariety;
	}
	public void setKiwifruitVariety(String kiwifruitVariety) {
		this.kiwifruitVariety = kiwifruitVariety;
	}
	
	@Override
	public String toString() {
		return "PlantingPlan [plantId=" + plantId + ", kiwifruitId=" + kiwifruitId + ", plantDensity=" + plantDensity
				+ ", plantYield=" + plantYield + ", plantAcultivar=" + plantAcultivar + ", plantAdensity="
				+ plantAdensity + ", plantAyield=" + plantAyield + ", plantTime=" + plantTime + ", plantStatus="
				+ plantStatus + ", kiwifruitVariety=" + kiwifruitVariety + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((kiwifruitId == null) ? 0 : kiwifruitId.hashCode());
		result = prime * result + ((kiwifruitVariety == null) ? 0 : kiwifruitVariety.hashCode());
		result = prime * result + ((plantAcultivar == null) ? 0 : plantAcultivar.hashCode());
		result = prime * result + ((plantAdensity == null) ? 0 : plantAdensity.hashCode());
		result = prime * result + ((plantAyield == null) ? 0 : plantAyield.hashCode());
		result = prime * result + ((plantDensity == null) ? 0 : plantDensity.hashCode());
		result = prime * result + ((plantId == null) ? 0 : plantId.hashCode());
		result = prime * result + ((plantStatus == null) ? 0 : plantStatus.hashCode());
		result = prime * result + ((plantTime == null) ? 0 : plantTime.hashCode());
		result = prime * result + ((plantYield == null) ? 0 : plantYield.hashCode());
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
		PlantingPlan other = (PlantingPlan) obj;
		if (kiwifruitId == null) {
			if (other.kiwifruitId != null)
				return false;
		} else if (!kiwifruitId.equals(other.kiwifruitId))
			return false;
		if (kiwifruitVariety == null) {
			if (other.kiwifruitVariety != null)
				return false;
		} else if (!kiwifruitVariety.equals(other.kiwifruitVariety))
			return false;
		if (plantAcultivar == null) {
			if (other.plantAcultivar != null)
				return false;
		} else if (!plantAcultivar.equals(other.plantAcultivar))
			return false;
		if (plantAdensity == null) {
			if (other.plantAdensity != null)
				return false;
		} else if (!plantAdensity.equals(other.plantAdensity))
			return false;
		if (plantAyield == null) {
			if (other.plantAyield != null)
				return false;
		} else if (!plantAyield.equals(other.plantAyield))
			return false;
		if (plantDensity == null) {
			if (other.plantDensity != null)
				return false;
		} else if (!plantDensity.equals(other.plantDensity))
			return false;
		if (plantId == null) {
			if (other.plantId != null)
				return false;
		} else if (!plantId.equals(other.plantId))
			return false;
		if (plantStatus == null) {
			if (other.plantStatus != null)
				return false;
		} else if (!plantStatus.equals(other.plantStatus))
			return false;
		if (plantTime == null) {
			if (other.plantTime != null)
				return false;
		} else if (!plantTime.equals(other.plantTime))
			return false;
		if (plantYield == null) {
			if (other.plantYield != null)
				return false;
		} else if (!plantYield.equals(other.plantYield))
			return false;
		return true;
	}
}
