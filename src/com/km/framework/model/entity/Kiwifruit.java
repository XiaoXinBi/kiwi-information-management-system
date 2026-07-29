package com.km.framework.model.entity;

public class Kiwifruit {
	private String kiwifruitId = null;
	private String kiwifruitVariety = null;
	private String kiwifruitPrice = null;
	
	public Kiwifruit() {
		// TODO Auto-generated constructor stub
	}
	public Kiwifruit(String kiwifruitId, String kiwifruitVariety, String kiwifruitPrice) {
		this.kiwifruitId = kiwifruitId;
		this.kiwifruitVariety = kiwifruitVariety;
		this.kiwifruitPrice = kiwifruitPrice;
	}
	
	public String getKiwifruitId() {
		return kiwifruitId;
	}
	public void setKiwifruitId(String kiwifruitId) {
		this.kiwifruitId = kiwifruitId;
	}
	public String getKiwifruitVariety() {
		return kiwifruitVariety;
	}
	public void setKiwifruitVariety(String kiwifruitVariety) {
		this.kiwifruitVariety = kiwifruitVariety;
	}
	public String getKiwifruitPrice() {
		return kiwifruitPrice;
	}
	public void setKiwifruitPrice(String kiwifruitPrice) {
		this.kiwifruitPrice = kiwifruitPrice;
	}
	
	@Override
	public String toString() {
		return "Kiwifruit [kiwifruitId=" + kiwifruitId + ", kiwifruitVariety=" + kiwifruitVariety + ", kiwifruitPrice="
				+ kiwifruitPrice + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((kiwifruitId == null) ? 0 : kiwifruitId.hashCode());
		result = prime * result + ((kiwifruitPrice == null) ? 0 : kiwifruitPrice.hashCode());
		result = prime * result + ((kiwifruitVariety == null) ? 0 : kiwifruitVariety.hashCode());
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
		Kiwifruit other = (Kiwifruit) obj;
		if (kiwifruitId == null) {
			if (other.kiwifruitId != null)
				return false;
		} else if (!kiwifruitId.equals(other.kiwifruitId))
			return false;
		if (kiwifruitPrice == null) {
			if (other.kiwifruitPrice != null)
				return false;
		} else if (!kiwifruitPrice.equals(other.kiwifruitPrice))
			return false;
		if (kiwifruitVariety == null) {
			if (other.kiwifruitVariety != null)
				return false;
		} else if (!kiwifruitVariety.equals(other.kiwifruitVariety))
			return false;
		return true;
	}
}
