package com.km.framework.model.entity;

public class Land {
	private String landId = null;
	private String landArea = null;
	private String landLocation = null;
	private String landSoil = null;
	private String landSoilUpadte = null;
	private String landStatus = null;
	private String orchardId = null;
	
	public Land() {
		// TODO Auto-generated constructor stub
	}
	public Land(String landId, String landArea, String landLocation, String landSoil) {
		this.landId = landId;
		this.landArea = landArea;
		this.landLocation = landLocation;
		this.landSoil = landSoil;
	}
	public Land(String landId, String landArea, String landLocation, String landSoil, String landSoilUpadte, String landStatus) {
		this.landId = landId;
		this.landArea = landArea;
		this.landLocation = landLocation;
		this.landSoil = landSoil;
		this.landSoilUpadte = landSoilUpadte;
		this.landStatus = landStatus;
	}
	public Land(String landId, String landArea, String landLocation, String landSoil, String landSoilUpadte,
			String landStatus, String orchardId) {
		this.landId = landId;
		this.landArea = landArea;
		this.landLocation = landLocation;
		this.landSoil = landSoil;
		this.landSoilUpadte = landSoilUpadte;
		this.landStatus = landStatus;
		this.orchardId = orchardId;
	}
	
	public String getLandId() {
		return landId;
	}
	public void setLandId(String landId) {
		this.landId = landId;
	}
	public String getLandArea() {
		return landArea;
	}
	public void setLandArea(String landArea) {
		this.landArea = landArea;
	}
	public String getLandLocation() {
		return landLocation;
	}
	public void setLandLocation(String landLocation) {
		this.landLocation = landLocation;
	}
	public String getLandSoil() {
		return landSoil;
	}
	public void setLandSoil(String landSoil) {
		this.landSoil = landSoil;
	}
	public String getLandSoilUpadte() {
		return landSoilUpadte;
	}
	public void setLandSoilUpadte(String landSoilUpadte) {
		this.landSoilUpadte = landSoilUpadte;
	}
	public String getLandStatus() {
		return landStatus;
	}
	public void setLandStatus(String landStatus) {
		this.landStatus = landStatus;
	}
	public String getOrchardId() {
		return orchardId;
	}
	public void setOrchardId(String orchardId) {
		this.orchardId = orchardId;
	}
	
	@Override
	public String toString() {
		return "Land [landId=" + landId + ", landArea=" + landArea + ", landLocation=" + landLocation + ", landSoil="
				+ landSoil + ", landSoilUpadte=" + landSoilUpadte + ", landStatus=" + landStatus + ", orchardId=" + orchardId + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((landArea == null) ? 0 : landArea.hashCode());
		result = prime * result + ((landId == null) ? 0 : landId.hashCode());
		result = prime * result + ((landLocation == null) ? 0 : landLocation.hashCode());
		result = prime * result + ((landSoil == null) ? 0 : landSoil.hashCode());
		result = prime * result + ((landSoilUpadte == null) ? 0 : landSoilUpadte.hashCode());
		result = prime * result + ((landStatus == null) ? 0 : landStatus.hashCode());
		result = prime * result + ((orchardId == null) ? 0 : orchardId.hashCode());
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
		Land other = (Land) obj;
		if (landArea == null) {
			if (other.landArea != null)
				return false;
		} else if (!landArea.equals(other.landArea))
			return false;
		if (landId == null) {
			if (other.landId != null)
				return false;
		} else if (!landId.equals(other.landId))
			return false;
		if (landLocation == null) {
			if (other.landLocation != null)
				return false;
		} else if (!landLocation.equals(other.landLocation))
			return false;
		if (landSoil == null) {
			if (other.landSoil != null)
				return false;
		} else if (!landSoil.equals(other.landSoil))
			return false;
		if (landSoilUpadte == null) {
			if (other.landSoilUpadte != null)
				return false;
		} else if (!landSoilUpadte.equals(other.landSoilUpadte))
			return false;
		if (landStatus == null) {
			if (other.landStatus != null)
				return false;
		} else if (!landStatus.equals(other.landStatus))
			return false;
		if (orchardId == null) {
			if (other.orchardId != null)
				return false;
		} else if (!orchardId.equals(other.orchardId))
			return false;
		return true;
	}
}
