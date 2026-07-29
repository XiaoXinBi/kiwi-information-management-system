package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.OrchardDAO;
import com.km.framework.model.entity.Kiwifruit;
import com.km.framework.model.entity.Land;
import com.km.framework.model.entity.Orchard;
import com.km.framework.model.entity.PlantingRecord;
import com.km.framework.model.entity.SpecialOrchard;
import com.km.framework.model.util.DBUtil;

public class OrchardDAOImpl implements OrchardDAO {

	@Override
	public boolean addOrchard(Orchard orchard) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into orchard(id_orchard, orchard_area, orchard_location) values('" + orchard.getOrchardId() + "', '" + orchard.getOrchardArea() + "', '" + orchard.getOrchardLocation() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}
	
	@Override
	public boolean addOrchard(Land land) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into land(id_land, land_area, land_location, land_soil) values('" + land.getLandId() + "', '" + land.getLandArea() + "', '" + land.getLandLocation() + "','" + land.getLandSoil() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}
	
	@Override
	public boolean addOrchard(String kiwifruitVariety, PlantingRecord plantingRecord) {
		DBUtil dbUtil = new DBUtil();
		ResultSet rs = null;
		String sql = "select id_kiwifruit from kiwifruit where kiwifruit_variety = '" + kiwifruitVariety + "'";
		String kiwifruitId = null;
		try {
			rs = dbUtil.query(sql);
			while(rs.next()) {
				kiwifruitId = rs.getString("id_kiwifruit");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		sql = "insert into planting_record(planting_record_date, kiwifruit_id, land_id) values('" + plantingRecord.getPlantingRecordDate() + "', '" + kiwifruitId + "','" + plantingRecord.getLandId() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeOrchard(String landId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from land where id_land = '" + landId + "' and land_status = 'ÒÑ·ÏÆú'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyOrchard(Orchard orchard) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update orchard set orchard_area = '" + orchard.getOrchardArea() + "', orchard_location = '" + orchard.getOrchardLocation() + "' where id_orchard = '" + orchard.getOrchardId() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}
	
	@Override
	public boolean modifyOrchard(Land land) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update land set land_area = '" + land.getLandArea() + "', land_location = '" + land.getLandLocation() + "', land_soil = '" + land.getLandSoil() + "', land_soil_update = '" + land.getLandSoilUpadte() + "', land_status = '" + land.getLandStatus() + "', orchard_id = '" + land.getOrchardId() + "' where id_land = '" + land.getLandId() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public SpecialOrchard findOrchard(String orchardId, String landId, String plantingRecordDate, String kiwifruitVariety) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from orchard join land on orchard.id_orchard = land.orchard_id join planting_record on land.id_land = planting_record.land_id join kiwifruit on planting_record.kiwifruit_id = kiwifruit.id_kiwifruit where id_orchard = '" + orchardId + "' and id_land = '" + landId + "' and planting_record_date = '" + plantingRecordDate + "' and kiwifruit_variety = '" + kiwifruitVariety + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Orchard torchard = new Orchard();
				Land tland = new Land();
				PlantingRecord tplantingRecord = new PlantingRecord();
				Kiwifruit tkiwifruit = new Kiwifruit();
				torchard.setOrchardId(rs.getString("orchard_id"));
				torchard.setOrchardArea(rs.getString("orchard_area"));
				torchard.setOrchardLocation(rs.getString("orchard_location"));
				tland.setLandId(rs.getString("land_id"));
				tland.setLandArea(rs.getString("land_area"));
				tland.setLandLocation(rs.getString("land_location"));
				tland.setLandSoil(rs.getString("land_soil"));
				tland.setLandSoilUpadte(rs.getString("land_soil_update"));
				tland.setLandStatus(rs.getString("land_status"));
				tland.setOrchardId(rs.getString("orchard_id"));
				tplantingRecord.setPlantingRecordId(rs.getString("id_planting_record"));
				tplantingRecord.setPlantingRecordDate(rs.getString("planting_record_date"));
				tplantingRecord.setKiwifruitId(rs.getString("kiwifruit_id"));
				tplantingRecord.setLandId(rs.getString("land_id"));
				tkiwifruit.setKiwifruitId(rs.getString("id_kiwifruit"));
				tkiwifruit.setKiwifruitVariety(rs.getString("kiwifruit_variety"));
//				tkiwifruit.setKiwifruitPrice(rs.getString("kiwifruit_price"));
//				tempOrchard.setOrchard(torchard);
//				tempOrchard.setLand(tland);
//				tempOrchard.setPlantingRecord(tplantingRecord);
//				tempOrchard.setKiwifruit(tkiwifruit);
				SpecialOrchard tempOrchard = new SpecialOrchard(torchard, tland, tplantingRecord, tkiwifruit);
				return tempOrchard;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public SpecialOrchard findOrchard() {
		DBUtil dbUtil = new DBUtil();
		String sql = "select orchard_id, orchard_location, land_id, land_area, land_location, land_soil, planting_record_date, kiwifruit_variety from orchard join land on orchard.id_orchard = land.orchard_id join planting_record on land.id_land = planting_record.land_id join kiwifruit on planting_record.kiwifruit_id = kiwifruit.id_kiwifruit";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				SpecialOrchard tempOrchard = new SpecialOrchard();
				Orchard torchard = new Orchard();
				Land tland = new Land();
				PlantingRecord tplantingRecord = new PlantingRecord();
				Kiwifruit tkiwifruit = new Kiwifruit();
				torchard.setOrchardId(rs.getString("orchard_id"));
				torchard.setOrchardLocation(rs.getString("orchard_location"));
				tland.setLandId(rs.getString("land_id"));
				tland.setLandArea(rs.getString("land_area"));
				tland.setLandLocation(rs.getString("land_location"));
				tland.setLandSoil(rs.getString("land_soil"));
				tplantingRecord.setPlantingRecordDate(rs.getString("planting_record_date"));
				tkiwifruit.setKiwifruitVariety(rs.getString("kiwifruit_variety"));
				tempOrchard.setOrchard(torchard);
				tempOrchard.setLand(tland);
				tempOrchard.setPlantingRecord(tplantingRecord);
				tempOrchard.setKiwifruit(tkiwifruit);
				return tempOrchard;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<SpecialOrchard> findOrchard(SpecialOrchard specialOrchard) {
		DBUtil dbUtil = new DBUtil();
		Orchard orchard = specialOrchard.getOrchard();
		String orchardId = null;
		if(orchard != null) {
			orchardId = orchard.getOrchardId();
		}
		Land land = specialOrchard.getLand();
		String landId = null;
		if(land != null) {
			landId = land.getLandId();
		}
		PlantingRecord plantingRecord = specialOrchard.getPlantingRecord();
		String plantingRecordDate = null;
		if(plantingRecord != null) {
			plantingRecordDate = plantingRecord.getPlantingRecordDate();
		}
		Kiwifruit kiwifruit = specialOrchard.getKiwifruit();
		String kiwifruitVariety = null;
		if(kiwifruit != null) {
			kiwifruitVariety = kiwifruit.getKiwifruitVariety();
		}
		String sql = "select * from orchard join land on orchard.id_orchard = land.orchard_id join planting_record on land.id_land = planting_record.land_id join kiwifruit on planting_record.kiwifruit_id = kiwifruit.id_kiwifruit where 1 = 1 ";
		if(orchardId != null && orchardId.length() > 0) {
			sql += "and orchard_id like '%" + orchardId + "%' ";
		}
		if(landId != null && landId.length() > 0) {
			sql += "and land_id like '%" + landId + "%' ";
		}
		if(plantingRecordDate != null && plantingRecordDate.length() > 0) {
			sql += "and planting_record_date like '%" + plantingRecordDate + "%'";
		}
		if(kiwifruitVariety != null && kiwifruitVariety.length() > 0) {
			sql += "and kiwifruit_variety like '%" + kiwifruitVariety + "%'";
		}
		List<SpecialOrchard> tempOrchardList = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			tempOrchardList = new ArrayList<>();
			while(rs.next()) {
				SpecialOrchard tempOrchard = new SpecialOrchard();
				Orchard torchard = new Orchard();
				Land tland = new Land();
				PlantingRecord tplantingRecord = new PlantingRecord();
				Kiwifruit tkiwifruit = new Kiwifruit();
				torchard.setOrchardId(rs.getString("orchard_id"));
				torchard.setOrchardLocation(rs.getString("orchard_location"));
				tland.setLandId(rs.getString("land_id"));
				tland.setLandArea(rs.getString("land_area"));
				tland.setLandLocation(rs.getString("land_location"));
				tland.setLandSoil(rs.getString("land_soil"));
				tland.setLandSoilUpadte(rs.getString("land_soil_update"));
				tland.setLandStatus(rs.getString("land_status"));
				tplantingRecord.setPlantingRecordId(rs.getString("id_planting_record"));
				tplantingRecord.setPlantingRecordDate(rs.getString("planting_record_date"));
				tkiwifruit.setKiwifruitVariety(rs.getString("kiwifruit_variety"));
				tempOrchard.setOrchard(torchard);
				tempOrchard.setLand(tland);
				tempOrchard.setPlantingRecord(tplantingRecord);
				tempOrchard.setKiwifruit(tkiwifruit);
				tempOrchardList.add(tempOrchard);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return tempOrchardList;
	}
	
}
