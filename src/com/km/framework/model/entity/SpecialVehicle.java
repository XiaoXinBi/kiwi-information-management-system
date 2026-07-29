package com.km.framework.model.entity;

public class SpecialVehicle {
	private TransportVehicle transportVehicle = null;
	private Driver driver = null;
	private VehicleDriver vehicleDriver = null;
	
	public SpecialVehicle() {
		// TODO Auto-generated constructor stub
	}
	public SpecialVehicle(TransportVehicle transportVehicle, Driver driver, VehicleDriver vehicleDriver) {
		this.transportVehicle = transportVehicle;
		this.driver = driver;
		this.vehicleDriver = vehicleDriver;
	}
	
	public TransportVehicle getTransportVehicle() {
		return transportVehicle;
	}
	public void setTransportVehicle(TransportVehicle transportVehicle) {
		this.transportVehicle = transportVehicle;
	}
	public Driver getDriver() {
		return driver;
	}
	public void setDriver(Driver driver) {
		this.driver = driver;
	}
	public VehicleDriver getVehicleDriver() {
		return vehicleDriver;
	}
	public void setVehicleDriver(VehicleDriver vehicleDriver) {
		this.vehicleDriver = vehicleDriver;
	}
}
