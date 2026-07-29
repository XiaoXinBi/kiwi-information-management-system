package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.Driver;
import com.km.framework.model.entity.SpecialVehicle;
import com.km.framework.model.entity.TransportVehicle;
import com.km.framework.model.entity.VehicleDriver;

public interface VehicleDAO {
	public boolean addVehicle(TransportVehicle transportVehicle);
	public boolean addVehicle(Driver driver);
	public boolean addVehicle(VehicleDriver vehicleDriver);
	
	public boolean removeVehicle(String vehicleId);
	
	public boolean modifyVehicle(TransportVehicle transportVehicle);
	public boolean modifyVehicle(Driver driver);
	
	public SpecialVehicle findVehicle(String vehicleId, String driverId);
	public boolean findVehicle(TransportVehicle transportVehicle);
	public List<TransportVehicle> findVehicle2(TransportVehicle transportVehicle);
	public boolean findVehicle(Driver driver);
	public List<SpecialVehicle> findVehicle(SpecialVehicle specialVehicle);
}
