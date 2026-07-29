package com.km.framework.model.entity;

public class Orchard {
	private String orchardId = null;
	private String orchardArea = null;
	private String orchardLocation = null;
	
	public Orchard() {
		// TODO Auto-generated constructor stub
	}
	public Orchard(String orchardId, String orchardArea, String orchardLocation) {
		this.orchardId = orchardId;
		this.orchardArea = orchardArea;
		this.orchardLocation = orchardLocation;
	}
	
	public String getOrchardId() {
		return orchardId;
	}
	public void setOrchardId(String orchardId) {
		this.orchardId = orchardId;
	}
	public String getOrchardArea() {
		return orchardArea;
	}
	public void setOrchardArea(String orchardArea) {
		this.orchardArea = orchardArea;
	}
	public String getOrchardLocation() {
		return orchardLocation;
	}
	public void setOrchardLocation(String orchardLocation) {
		this.orchardLocation = orchardLocation;
	}
	
	@Override
	public String toString() {
		return "Orchard [orchardId=" + orchardId + ", orchardArea=" + orchardArea + ", orchardLocation="
				+ orchardLocation + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((orchardArea == null) ? 0 : orchardArea.hashCode());
		result = prime * result + ((orchardId == null) ? 0 : orchardId.hashCode());
		result = prime * result + ((orchardLocation == null) ? 0 : orchardLocation.hashCode());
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
		Orchard other = (Orchard) obj;
		if (orchardArea == null) {
			if (other.orchardArea != null)
				return false;
		} else if (!orchardArea.equals(other.orchardArea))
			return false;
		if (orchardId == null) {
			if (other.orchardId != null)
				return false;
		} else if (!orchardId.equals(other.orchardId))
			return false;
		if (orchardLocation == null) {
			if (other.orchardLocation != null)
				return false;
		} else if (!orchardLocation.equals(other.orchardLocation))
			return false;
		return true;
	}
}
