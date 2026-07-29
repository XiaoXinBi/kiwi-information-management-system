package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.VehicleDAO;
import com.km.framework.model.entity.Driver;
import com.km.framework.model.entity.SpecialVehicle;
import com.km.framework.model.entity.TransportVehicle;
import com.km.framework.model.entity.VehicleDriver;
import com.km.framework.model.util.DBUtil;

public class VehicleDAOImpl implements VehicleDAO {

	@Override
	public boolean addVehicle(TransportVehicle transportVehicle) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into transport_vehicle(id_vehicle, vehicle_license_plate, vehicle_load_capacity, vehicle_real_location, vehicle_transport_status, vehicle_status) values('" + transportVehicle.getVehicleId() + "', '" + transportVehicle.getVehicleLicensePlate() + "', '" + transportVehicle.getVehicleLoadCapacity() + "','" + transportVehicle.getVehicleRealLocation() + "', '" + transportVehicle.getVehicleTransportStatus() + "', '" + transportVehicle.getVehicleStatus() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}
	
	@Override
	public boolean addVehicle(Driver driver) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into driver(id_driver, driver_name, driver_telephone) values('" + driver.getDriverId() + "', '" + driver.getDriverName() + "', '" + driver.getDriverTelephone() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}
	
	@Override
	public boolean addVehicle(VehicleDriver vehicleDriver) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into vehicle_driver(id_vehicle_driver, vehicle_id, driver_id) values('" + vehicleDriver.getVehicleDriverId() + "', '" + vehicleDriver.getVehicleId() + "', '" + vehicleDriver.getDriverId() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}
	
	@Override
	public boolean removeVehicle(String vehicleId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from transport_vehicle where id_vehicle = '" + vehicleId + "' and vehicle_status = 'ÒÑ±¨·Ï'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyVehicle(TransportVehicle transportVehicle) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update transport_vehicle set vehicle_license_plate = '" + transportVehicle.getVehicleLicensePlate() + "', vehicle_load_capacity = '" + transportVehicle.getVehicleLoadCapacity() + "', vehicle_real_location = '" + transportVehicle.getVehicleRealLocation() + "', vehicle_transport_status = '" + transportVehicle.getVehicleTransportStatus() + "', vehicle_status = '" + transportVehicle.getVehicleStatus() + "' where id_vehicle = '" + transportVehicle.getVehicleId() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}
	
	@Override
	public boolean modifyVehicle(Driver driver) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update driver set driver_name = '" + driver.getDriverName() + "', driver_telephone = '" + driver.getDriverTelephone() + "' where id_driver = '" + driver.getDriverId() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}
	
	@Override
	public SpecialVehicle findVehicle(String vehicleId, String driverId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from transport_vehicle join vehicle_driver on transport_vehicle.id_vehicle = vehicle_driver.vehicle_id join driver on driver.id_driver = vehicle_driver.driver_id where id_vehicle = '" + vehicleId + "' and id_driver = '" + driverId + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				SpecialVehicle tempVehicle = new SpecialVehicle(new TransportVehicle(), new Driver(), new VehicleDriver());
				TransportVehicle tvehicle = tempVehicle.getTransportVehicle();
				Driver tdriver = tempVehicle.getDriver();
				VehicleDriver tvd = tempVehicle.getVehicleDriver();
				tvehicle.setVehicleId(rs.getString("id_vehicle"));
				tvehicle.setVehicleLicensePlate(rs.getString("vehicle_license_plate"));
				tvehicle.setVehicleLoadCapacity(rs.getString("vehicle_load_capacity"));
				tvehicle.setVehicleRealLocation(rs.getString("vehicle_real_location"));
				tvehicle.setVehicleTransportStatus(rs.getString("vehicle_transport_status"));
				tvehicle.setVehicleStatus(rs.getString("vehicle_status"));
				tdriver.setDriverId(rs.getString("id_driver"));
				tdriver.setDriverName(rs.getString("driver_name"));
				tdriver.setDriverTelephone(rs.getString("driver_telephone"));
				tvd.setVehicleDriverId(rs.getString("id_vehicle_driver"));
				tvd.setVehicleId(rs.getString("vehicle_id"));
				tvd.setDriverId(rs.getString("driver_id"));
				tempVehicle.setTransportVehicle(tvehicle);
				tempVehicle.setDriver(tdriver);
				tempVehicle.setVehicleDriver(tvd);
				return tempVehicle;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public boolean findVehicle(TransportVehicle transportVehicle) {
		DBUtil dbUtil = new DBUtil();
		String id = transportVehicle.getVehicleId();
		String licensePlate = transportVehicle.getVehicleLicensePlate();
		String loadCapacity = transportVehicle.getVehicleLoadCapacity();
		String sql = "select * from transport_vehicle where 1 = 1 ";
		if(id != null && id.length() > 0) {
			sql += "and id_vehicle like '%" + id + "%' ";
		}
		if(licensePlate != null && licensePlate.length() > 0) {
			sql += "and vehicle_license_plate like '%" + licensePlate + "%' ";
		}
		if(loadCapacity != null && loadCapacity.length() > 0) {
			sql += "and vehicle_load_capacity like '%" + loadCapacity + "%'";
		}
		List<TransportVehicle> tempTransportVehicleList = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			tempTransportVehicleList = new ArrayList<>();
			while(rs.next()) {
				TransportVehicle tempTransportVehicle = new TransportVehicle();
				tempTransportVehicle.setVehicleId(rs.getString("id_vehicle"));
				tempTransportVehicle.setVehicleLicensePlate(rs.getString("vehicle_license_plate"));
				tempTransportVehicle.setVehicleLoadCapacity(rs.getString("vehicle_load_capacity"));
				tempTransportVehicleList.add(tempTransportVehicle);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(tempTransportVehicleList != null && tempTransportVehicleList.size() == 1) {
			return true;
		}
		return false;
	}
	
	@Override
	public List<TransportVehicle> findVehicle2(TransportVehicle transportVehicle) {
		DBUtil dbUtil = new DBUtil();
		String id = transportVehicle.getVehicleId();
		String licensePlate = transportVehicle.getVehicleLicensePlate();
		String loadCapacity = transportVehicle.getVehicleLoadCapacity();
		String sql = "select * from transport_vehicle where 1 = 1 ";
		if(id != null && id.length() > 0) {
			sql += "and id_vehicle like '%" + id + "%' ";
		}
		if(licensePlate != null && licensePlate.length() > 0) {
			sql += "and vehicle_license_plate like '%" + licensePlate + "%' ";
		}
		if(loadCapacity != null && loadCapacity.length() > 0) {
			sql += "and vehicle_load_capacity like '%" + loadCapacity + "%'";
		}
		List<TransportVehicle> tempTransportVehicleList = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			tempTransportVehicleList = new ArrayList<>();
			while(rs.next()) {
				TransportVehicle tempTransportVehicle = new TransportVehicle();
				tempTransportVehicle.setVehicleId(rs.getString("id_vehicle"));
				tempTransportVehicle.setVehicleLicensePlate(rs.getString("vehicle_license_plate"));
				tempTransportVehicle.setVehicleLoadCapacity(rs.getString("vehicle_load_capacity"));
				tempTransportVehicle.setVehicleRealLocation(rs.getString("vehicle_real_location"));
				tempTransportVehicle.setVehicleTransportStatus(rs.getString("vehicle_transport_status"));
				tempTransportVehicle.setVehicleStatus(rs.getString("vehicle_status"));
				tempTransportVehicleList.add(tempTransportVehicle);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return tempTransportVehicleList;
	}
	
	@Override
	public boolean findVehicle(Driver driver) {
		DBUtil dbUtil = new DBUtil();
		String id = driver.getDriverId();
		String name = driver.getDriverName();
		String telephone = driver.getDriverTelephone();
		String sql = "select * from driver where 1 = 1 ";
		if(id != null && id.length() > 0) {
			sql += "and id_driver like '%" + id + "%' ";
		}
		if(name != null && name.length() > 0) {
			sql += "and driver_name like '%" + name + "%' ";
		}
		if(telephone != null && telephone.length() > 0) {
			sql += "and driver_telephone like '%" + telephone + "%'";
		}
		List<Driver> tempDriverList = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			tempDriverList = new ArrayList<>();
			while(rs.next()) {
				Driver tempDriver = new Driver();
				tempDriver.setDriverId(rs.getString("id_driver"));
				tempDriver.setDriverName(rs.getString("driver_name"));
				tempDriver.setDriverTelephone(rs.getString("driver_telephone"));
				tempDriverList.add(tempDriver);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(tempDriverList != null && tempDriverList.size() == 1) {
			return true;
		}
		return false;
	}

	@Override
	public List<SpecialVehicle> findVehicle(SpecialVehicle specialVehicle) {
		DBUtil dbUtil = new DBUtil();
		TransportVehicle transportVehicle = specialVehicle.getTransportVehicle();
		String vehicleId = null;
		if(transportVehicle != null) {
			vehicleId = transportVehicle.getVehicleId();
		}
		Driver driver = specialVehicle.getDriver();
		String driverId = null;
		if(driver != null) {
			driverId = driver.getDriverId();
		}
		VehicleDriver vehicleDriver = specialVehicle.getVehicleDriver();
		String vdId = null;
		if(vehicleDriver != null) {
			vdId = vehicleDriver.getVehicleDriverId();
		}
		String sql = "select * from transport_vehicle join vehicle_driver on transport_vehicle.id_vehicle = vehicle_driver.vehicle_id join driver on driver.id_driver = vehicle_driver.driver_id where 1 = 1 ";
		if(vehicleId != null && vehicleId.length() > 0) {
			sql += "and id_vehicle like '%" + vehicleId + "%' ";
		}
		if(driverId != null && driverId.length() > 0) {
			sql += "and id_driver like '%" + driverId + "%' ";
		}
		if(vdId != null && vdId.length() > 0) {
			sql += "and id_vehicle_driver like '%" + vdId + "%'";
		}
		List<SpecialVehicle> tempVehicleList = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			tempVehicleList = new ArrayList<>();
			while(rs.next()) {
				SpecialVehicle tempVehicle = new SpecialVehicle(new TransportVehicle(), new Driver(), new VehicleDriver());
				TransportVehicle tvehicle = tempVehicle.getTransportVehicle();
				Driver tdriver = tempVehicle.getDriver();
				VehicleDriver tvd = tempVehicle.getVehicleDriver();
				tvehicle.setVehicleId(rs.getString("id_vehicle"));
				tvehicle.setVehicleLicensePlate(rs.getString("vehicle_license_plate"));
				tvehicle.setVehicleLoadCapacity(rs.getString("vehicle_load_capacity"));
				tvehicle.setVehicleRealLocation(rs.getString("vehicle_real_location"));
				tvehicle.setVehicleTransportStatus(rs.getString("vehicle_transport_status"));
				tvehicle.setVehicleStatus(rs.getString("vehicle_status"));
				tdriver.setDriverId(rs.getString("id_driver"));
				tdriver.setDriverName(rs.getString("driver_name"));
				tdriver.setDriverTelephone(rs.getString("driver_telephone"));
				tvd.setVehicleDriverId(rs.getString("id_vehicle_driver"));
				tvd.setVehicleId(rs.getString("vehicle_id"));
				tvd.setDriverId(rs.getString("driver_id"));
				tempVehicle.setTransportVehicle(tvehicle);
				tempVehicle.setDriver(tdriver);
				tempVehicle.setVehicleDriver(tvd);
				tempVehicleList.add(tempVehicle);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return tempVehicleList;
	}
	
}
