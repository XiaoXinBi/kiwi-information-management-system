package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.ProductDAO;
import com.km.framework.model.entity.Product;
import com.km.framework.model.util.DBUtil;

public class ProductDAOImpl implements ProductDAO {

	@Override
	public boolean addProduct(Product product) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into product(id_product, product_specification, product_quantity, product_production_date, product_shelf_life, product_status) values('" 
				+ product.getIdProduct() + "','" 
				+ product.getProductSpecification() + "','" 
				+ product.getProductQuantity() + "','" 
				+ product.getProductProductionDate() + "','" 
				+ product.getProductShelfLife() + "','" 
				+ product.getProductStatus() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeProduct(String idProduct) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from product where id_product = '" + idProduct + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyProduct(Product product) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update product set "
				+ "product_specification = '" + product.getProductSpecification() + "', "
				+ "product_quantity = '" + product.getProductQuantity() + "', "
				+ "product_production_date = '" + product.getProductProductionDate() + "', "
				+ "product_shelf_life = '" + product.getProductShelfLife() + "', "
				+ "product_status = '" + product.getProductStatus() + "' "
				+ "where id_product = '" + product.getIdProduct() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public Product findProduct(String idProduct) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from product where id_product = '" + idProduct + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Product p = new Product();
				p.setIdProduct(rs.getString("id_product"));
				p.setProductSpecification(rs.getString("product_specification"));
				p.setProductQuantity(rs.getString("product_quantity"));
				p.setProductProductionDate(rs.getString("product_production_date"));
				p.setProductShelfLife(rs.getString("product_shelf_life"));
				p.setProductStatus(rs.getString("product_status"));
				return p;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Product> findProduct(Product product) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from product where 1=1 ";
		if(product.getIdProduct()!=null && product.getIdProduct().length()>0) {
			sql += "and id_product like '%"+product.getIdProduct()+"%' ";
		}
		List<Product> list = new ArrayList<>();
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Product p = new Product();
				p.setIdProduct(rs.getString("id_product"));
				p.setProductSpecification(rs.getString("product_specification"));
				p.setProductQuantity(rs.getString("product_quantity"));
				p.setProductProductionDate(rs.getString("product_production_date"));
				p.setProductShelfLife(rs.getString("product_shelf_life"));
				p.setProductStatus(rs.getString("product_status"));
				list.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}