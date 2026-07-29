package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.Product;

public interface ProductDAO {
	public boolean addProduct(Product product);
	
	public boolean removeProduct(String idProduct);
	
	public boolean modifyProduct(Product product);
	
	public Product findProduct(String idProduct);
	public List<Product> findProduct(Product product);
}
