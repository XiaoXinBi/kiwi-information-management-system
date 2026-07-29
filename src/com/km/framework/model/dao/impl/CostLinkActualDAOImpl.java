package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.CostLinkActualDAO;
import com.km.framework.model.entity.CostLinkActual;
import com.km.framework.model.util.DBUtil;

public class CostLinkActualDAOImpl implements CostLinkActualDAO {

	@Override
	public boolean addCostLinkActual(CostLinkActual costLinkActual) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into cost_link_actual(id_link, link_Artifical, link_material, link_equipment) values('" + costLinkActual.getIdLink() + "','" + costLinkActual.getLinkArtifical() + "','" + costLinkActual.getLinkMaterial() +  "','" + costLinkActual.getLinkEquipment() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeCostLinkActual(String idLink) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from cost_link_actual where id_link = '" + idLink + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyCostLinkActual(CostLinkActual costLinkActual) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update cost_link_actual set link_Artifical = '" + costLinkActual.getLinkArtifical() + "', link_material = '" + costLinkActual.getLinkMaterial() + "', link_equipment = '" + costLinkActual.getLinkEquipment() + "' where id_link = '" + costLinkActual.getIdLink() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public CostLinkActual findCostLinkActual(String idLink) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from cost_link_actual where id_link = '" + idLink + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				CostLinkActual costLinkActual = new CostLinkActual();
				costLinkActual.setIdLink(rs.getString("id_link"));
				costLinkActual.setLinkArtifical(rs.getString("link_artifical"));
				costLinkActual.setLinkMaterial(rs.getString("link_material"));
				costLinkActual.setLinkEquipment(rs.getString("link_equipment"));
				return costLinkActual;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<CostLinkActual> findCostLinkActual(CostLinkActual costLinkActual) {
		DBUtil dbUtil = new DBUtil();
		String idLink = costLinkActual.getIdLink();
		String linkArtifical = costLinkActual.getLinkArtifical();
		String linkMaterial = costLinkActual.getLinkMaterial();
		String linkEquipment = costLinkActual.getLinkEquipment();
		String sql = "select * from cost_link_actual where 1 = 1 ";
		if(idLink != null && idLink.length() > 0) {
			sql += "and id_link like '%" + idLink + "%' ";
		}
		if(linkArtifical != null && linkArtifical.length() > 0) {
			sql += "and link_Artifical like '%" + linkArtifical + "%' ";
		}
		if(linkMaterial != null && linkMaterial.length() > 0) {
			sql += "and link_material like '%" + linkMaterial + "%'";
		}
		if(linkEquipment != null && linkEquipment.length() > 0) {
			sql += "and link_equipment like '%" + linkEquipment + "%'";
		}
		List<CostLinkActual> costLinkActuals = null;
		try {
			ResultSet rs = dbUtil.query(sql);
			costLinkActuals = new ArrayList<>();
			while(rs.next()) {
				CostLinkActual tempCostLinkActual = new CostLinkActual();
				tempCostLinkActual.setIdLink(rs.getString("id_link"));
				tempCostLinkActual.setLinkArtifical(rs.getString("link_artifical"));
				tempCostLinkActual.setLinkMaterial(rs.getString("link_material"));
				tempCostLinkActual.setLinkEquipment(rs.getString("link_equipment"));
				costLinkActuals.add(tempCostLinkActual);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return costLinkActuals;
	}

}
