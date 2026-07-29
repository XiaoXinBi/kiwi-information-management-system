package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.PlantingPlanDAO;
import com.km.framework.model.entity.PlantingPlan;
import com.km.framework.model.util.DBUtil;

public class PlantingPlanDAOImpl implements PlantingPlanDAO {

	@Override
	public boolean addPlantingPlan(String kiwifruitVariety, PlantingPlan plantingPlan) {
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
		sql = "insert into planting_plan(id_plant, kiwifruit_id, plant_density, plant_yield, plant_time, plant_acultivar, plant_adensity, plant_ayield) values('" + plantingPlan.getPlantId() + "', '" + kiwifruitId + "', '" + plantingPlan.getPlantDensity() + "', '" + plantingPlan.getPlantYield() + "', '" + plantingPlan.getPlantTime() + "', '" + plantingPlan.getPlantAcultivar() + "', '" + plantingPlan.getPlantAdensity() + "', '" + plantingPlan.getPlantAyield() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removePlantingPlan(String plantId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from planting_plan where id_plant = '" + plantId + "' and plant_status = 'ÎÞÐ§'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyPlantingPlan(PlantingPlan plantingPlan) {
		DBUtil dbUtil = new DBUtil();
		ResultSet rs = null;
		String kiwifruitVariety = plantingPlan.getKiwifruitVariety();
		String kiwifruitId = null;
		String sql = "select id_kiwifruit from kiwifruit where kiwifruit_variety = '" + kiwifruitVariety + "'";
		try {
			rs = dbUtil.query(sql);
			while(rs.next()) {
				kiwifruitId = rs.getString("id_kiwifruit");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		sql = "update planting_plan set kiwifruit_id = '" + kiwifruitId + "', plant_density = '" + plantingPlan.getPlantDensity() + "', plant_yield = '" + plantingPlan.getPlantYield() + "' plant_acultivar = '" + plantingPlan.getPlantAcultivar() + "', plant_adensity = '" + plantingPlan.getPlantAdensity() + "', plant_ayield = '" + plantingPlan.getPlantAyield() + "', plant_time = '" + plantingPlan.getPlantTime() + "', plant_status = '" + plantingPlan.getPlantStatus() + "' where id_plant = '" + plantingPlan.getPlantId() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public PlantingPlan findPlantingPlan(String plantId) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from planting_plan left join kiwifruit on planting_plan.kiwifruit_id = kiwifruit.id_kiwifruit where id_plant = '" + plantId + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				PlantingPlan temporgType = new PlantingPlan();
				temporgType.setPlantId(rs.getString("id_plant"));
				temporgType.setKiwifruitId(rs.getString("kiwifruit_id"));
				temporgType.setPlantDensity(rs.getString("plant_density"));
				temporgType.setPlantYield(rs.getString("plant_yield"));
				temporgType.setPlantAcultivar(rs.getString("plant_acultivar"));
				temporgType.setPlantAdensity(rs.getString("plant_adensity"));
				temporgType.setPlantAyield(rs.getString("plant_ayield"));
				temporgType.setPlantTime(rs.getString("plant_time"));
				temporgType.setPlantStatus(rs.getString("plant_status"));
				temporgType.setKiwifruitVariety(rs.getString("kiwifruit_variety"));
				return temporgType;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<PlantingPlan> findPlantingPlan(PlantingPlan plantingPlan) {
		DBUtil dbUtil = new DBUtil();
		String id = plantingPlan.getPlantId();
		String kiwifruitId = plantingPlan.getKiwifruitId();
		String density = plantingPlan.getPlantDensity();
		String yield = plantingPlan.getPlantYield();
		String acultivar = plantingPlan.getPlantAcultivar();
		String adensity = plantingPlan.getPlantAdensity();
		String ayield = plantingPlan.getPlantAyield();
		String time = plantingPlan.getPlantTime();
		String status = plantingPlan.getPlantStatus();
		String kiwifruitVariety = plantingPlan.getKiwifruitVariety();
		String sql = "select * from planting_plan left join kiwifruit on planting_plan.kiwifruit_id = kiwifruit.id_kiwifruit where 1 = 1 ";
		if(id != null && id.length() > 0) {
			sql += "and id_plant like '%" + id + "%' ";
		}
		if(kiwifruitId != null && kiwifruitId.length() > 0) {
			sql += "and kiwifruit_id like '%" + kiwifruitId + "%' ";
		}
		if(density != null && density.length() > 0) {
			sql += "and plant_density like '%" + density + "%'";
		}
		if(yield != null && yield.length() > 0) {
			sql += "and plant_yield like '%" + yield + "%' ";
		}
		if(acultivar != null && acultivar.length() > 0) {
			sql += "and plant_acultivar like '%" + acultivar + "%' ";
		}
		if(adensity != null && adensity.length() > 0) {
			sql += "and plant_adensity like '%" + adensity + "%'";
		}
		if(ayield != null && ayield.length() > 0) {
			sql += "and plant_ayield like '%" + ayield + "%' ";
		}
		if(time != null && time.length() > 0) {
			sql += "and plant_time like '%" + time + "%' ";
		}
		if(status != null && status.length() > 0) {
			sql += "and plant_status like '%" + status + "%'";
		}
		if(kiwifruitVariety != null && kiwifruitVariety.length() > 0) {
			sql += "and kiwifruit_variety like '%" + kiwifruitVariety + "%' ";
		}
		List<PlantingPlan> tempPlantingPlanList = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			tempPlantingPlanList = new ArrayList<>();
			while(rs.next()) {
				PlantingPlan temporgType = new PlantingPlan();
				temporgType.setPlantId(rs.getString("id_plant"));
				temporgType.setKiwifruitId(rs.getString("kiwifruit_id"));
				temporgType.setPlantDensity(rs.getString("plant_density"));
				temporgType.setPlantYield(rs.getString("plant_yield"));
				temporgType.setPlantAcultivar(rs.getString("plant_acultivar"));
				temporgType.setPlantAdensity(rs.getString("plant_adensity"));
				temporgType.setPlantAyield(rs.getString("plant_ayield"));
				temporgType.setPlantTime(rs.getString("plant_time"));
				temporgType.setPlantStatus(rs.getString("plant_status"));
				temporgType.setKiwifruitVariety(rs.getString("kiwifruit_variety"));
				tempPlantingPlanList.add(temporgType);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return tempPlantingPlanList;
	}

}
