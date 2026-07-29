package com.km.framework.model.entity;

public class Driver {
	private String driverId = null;
	private String driverName = null;
	private String driverTelephone = null;
	
	public Driver() {
		// TODO Auto-generated constructor stub
	}
	public Driver(String driverId, String driverName, String driverTelephone) {
		this.driverId = driverId;
		this.driverName = driverName;
		this.driverTelephone = driverTelephone;
	}
	
	public String getDriverId() {
		return driverId;
	}
	public void setDriverId(String driverId) {
		this.driverId = driverId;
	}
	public String getDriverName() {
		return driverName;
	}
	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}
	public String getDriverTelephone() {
		return driverTelephone;
	}
	public void setDriverTelephone(String driverTelephone) {
		this.driverTelephone = driverTelephone;
	}
	
	@Override
	public String toString() {
		return "Driver [driverId=" + driverId + ", driverName=" + driverName + ", driverTelephone=" + driverTelephone
				+ "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((driverId == null) ? 0 : driverId.hashCode());
		result = prime * result + ((driverName == null) ? 0 : driverName.hashCode());
		result = prime * result + ((driverTelephone == null) ? 0 : driverTelephone.hashCode());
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
		Driver other = (Driver) obj;
		if (driverId == null) {
			if (other.driverId != null)
				return false;
		} else if (!driverId.equals(other.driverId))
			return false;
		if (driverName == null) {
			if (other.driverName != null)
				return false;
		} else if (!driverName.equals(other.driverName))
			return false;
		if (driverTelephone == null) {
			if (other.driverTelephone != null)
				return false;
		} else if (!driverTelephone.equals(other.driverTelephone))
			return false;
		return true;
	}
}
