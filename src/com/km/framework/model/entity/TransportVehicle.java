package com.km.framework.model.entity;

public class TransportVehicle {
	private String vehicleId = null;
	private String vehicleLicensePlate = null;
	private String vehicleLoadCapacity = null;
	private String vehicleRealLocation = null;
	private String vehicleTransportStatus = null;
	private String vehicleStatus = null;
	
	public TransportVehicle() {
		// TODO Auto-generated constructor stub
	}
	public TransportVehicle(String vehicleId, String vehicleLicensePlate) {
		this.vehicleId = vehicleId;
		this.vehicleLicensePlate = vehicleLicensePlate;
	}
	public TransportVehicle(String vehicleId, String vehicleLicensePlate, String vehicleLoadCapacity) {
		this.vehicleId = vehicleId;
		this.vehicleLicensePlate = vehicleLicensePlate;
		this.vehicleLoadCapacity = vehicleLoadCapacity;
	}
	public TransportVehicle(String vehicleId, String vehicleLicensePlate, String vehicleLoadCapacity,
			String vehicleRealLocation, String vehicleTransportStatus, String vehicleStatus) {
		this.vehicleId = vehicleId;
		this.vehicleLicensePlate = vehicleLicensePlate;
		this.vehicleLoadCapacity = vehicleLoadCapacity;
		this.vehicleRealLocation = vehicleRealLocation;
		this.vehicleTransportStatus = vehicleTransportStatus;
		this.vehicleStatus = vehicleStatus;
	}
	
	public String getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(String vehicleId) {
		this.vehicleId = vehicleId;
	}
	public String getVehicleLicensePlate() {
		return vehicleLicensePlate;
	}
	public void setVehicleLicensePlate(String vehicleLicensePlate) {
		this.vehicleLicensePlate = vehicleLicensePlate;
	}
	public String getVehicleLoadCapacity() {
		return vehicleLoadCapacity;
	}
	public void setVehicleLoadCapacity(String vehicleLoadCapacity) {
		this.vehicleLoadCapacity = vehicleLoadCapacity;
	}
	public String getVehicleRealLocation() {
		return vehicleRealLocation;
	}
	public void setVehicleRealLocation(String vehicleRealLocation) {
		this.vehicleRealLocation = vehicleRealLocation;
	}
	public String getVehicleTransportStatus() {
		return vehicleTransportStatus;
	}
	public void setVehicleTransportStatus(String vehicleTransportStatus) {
		this.vehicleTransportStatus = vehicleTransportStatus;
	}
	public String getVehicleStatus() {
		return vehicleStatus;
	}
	public void setVehicleStatus(String vehicleStatus) {
		this.vehicleStatus = vehicleStatus;
	}
	
	@Override
	public String toString() {
		return "TransportVehicle [vehicleId=" + vehicleId + ", vehicleLicensePlate=" + vehicleLicensePlate
				+ ", vehicleLoadCapacity=" + vehicleLoadCapacity + ", vehicleRealLocation=" + vehicleRealLocation
				+ ", vehicleTransportStatus=" + vehicleTransportStatus + ", vehicleStatus=" + vehicleStatus + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((vehicleId == null) ? 0 : vehicleId.hashCode());
		result = prime * result + ((vehicleLicensePlate == null) ? 0 : vehicleLicensePlate.hashCode());
		result = prime * result + ((vehicleLoadCapacity == null) ? 0 : vehicleLoadCapacity.hashCode());
		result = prime * result + ((vehicleRealLocation == null) ? 0 : vehicleRealLocation.hashCode());
		result = prime * result + ((vehicleStatus == null) ? 0 : vehicleStatus.hashCode());
		result = prime * result + ((vehicleTransportStatus == null) ? 0 : vehicleTransportStatus.hashCode());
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
		TransportVehicle other = (TransportVehicle) obj;
		if (vehicleId == null) {
			if (other.vehicleId != null)
				return false;
		} else if (!vehicleId.equals(other.vehicleId))
			return false;
		if (vehicleLicensePlate == null) {
			if (other.vehicleLicensePlate != null)
				return false;
		} else if (!vehicleLicensePlate.equals(other.vehicleLicensePlate))
			return false;
		if (vehicleLoadCapacity == null) {
			if (other.vehicleLoadCapacity != null)
				return false;
		} else if (!vehicleLoadCapacity.equals(other.vehicleLoadCapacity))
			return false;
		if (vehicleRealLocation == null) {
			if (other.vehicleRealLocation != null)
				return false;
		} else if (!vehicleRealLocation.equals(other.vehicleRealLocation))
			return false;
		if (vehicleStatus == null) {
			if (other.vehicleStatus != null)
				return false;
		} else if (!vehicleStatus.equals(other.vehicleStatus))
			return false;
		if (vehicleTransportStatus == null) {
			if (other.vehicleTransportStatus != null)
				return false;
		} else if (!vehicleTransportStatus.equals(other.vehicleTransportStatus))
			return false;
		return true;
	}
}
