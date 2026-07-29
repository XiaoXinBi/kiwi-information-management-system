package com.km.framework.model.entity;

public class VehicleDriver {
	private String vehicleDriverId = null;
	private String vehicleId = null;
	private String driverId = null;
	
	public VehicleDriver() {
		// TODO Auto-generated constructor stub
	}
	public VehicleDriver(String vehicleId, String driverId) {
		this.vehicleId = vehicleId;
		this.driverId = driverId;
	}
	public VehicleDriver(String vehicleDriverId, String vehicleId, String driverId) {
		this.vehicleDriverId = vehicleDriverId;
		this.vehicleId = vehicleId;
		this.driverId = driverId;
	}
	
	public String getVehicleDriverId() {
		return vehicleDriverId;
	}
	public void setVehicleDriverId(String vehicleDriverId) {
		this.vehicleDriverId = vehicleDriverId;
	}
	public String getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(String vehicleId) {
		this.vehicleId = vehicleId;
	}
	public String getDriverId() {
		return driverId;
	}
	public void setDriverId(String driverId) {
		this.driverId = driverId;
	}
	
	@Override
	public String toString() {
		return "VehicleDriver [vehicleDriverId=" + vehicleDriverId + ", vehicleId=" + vehicleId + ", driverId="
				+ driverId + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((driverId == null) ? 0 : driverId.hashCode());
		result = prime * result + ((vehicleDriverId == null) ? 0 : vehicleDriverId.hashCode());
		result = prime * result + ((vehicleId == null) ? 0 : vehicleId.hashCode());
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
		VehicleDriver other = (VehicleDriver) obj;
		if (driverId == null) {
			if (other.driverId != null)
				return false;
		} else if (!driverId.equals(other.driverId))
			return false;
		if (vehicleDriverId == null) {
			if (other.vehicleDriverId != null)
				return false;
		} else if (!vehicleDriverId.equals(other.vehicleDriverId))
			return false;
		if (vehicleId == null) {
			if (other.vehicleId != null)
				return false;
		} else if (!vehicleId.equals(other.vehicleId))
			return false;
		return true;
	}
}
