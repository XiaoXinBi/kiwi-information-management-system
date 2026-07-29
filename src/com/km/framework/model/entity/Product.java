package com.km.framework.model.entity;

public class Product {
	private String idProduct = null;
	private String productSpecification = null;
	private String productQuantity = null;
	private String productProductionDate = null;
	private String productShelfLife = null;
	private String productStatus = null;
	
	public Product() {
		// TODO Auto-generated constructor stub
	}

	public Product(String idProduct, String productSpecification, String productQuantity, String productProductionDate,
			String productShelfLife, String productStatus) {
		this.idProduct = idProduct;
		this.productSpecification = productSpecification;
		this.productQuantity = productQuantity;
		this.productProductionDate = productProductionDate;
		this.productShelfLife = productShelfLife;
		this.productStatus = productStatus;
	}

	public String getIdProduct() {
		return idProduct;
	}

	public void setIdProduct(String idProduct) {
		this.idProduct = idProduct;
	}

	public String getProductSpecification() {
		return productSpecification;
	}

	public void setProductSpecification(String productSpecification) {
		this.productSpecification = productSpecification;
	}

	public String getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(String productQuantity) {
		this.productQuantity = productQuantity;
	}

	public String getProductProductionDate() {
		return productProductionDate;
	}

	public void setProductProductionDate(String productProductionDate) {
		this.productProductionDate = productProductionDate;
	}

	public String getProductShelfLife() {
		return productShelfLife;
	}

	public void setProductShelfLife(String productShelfLife) {
		this.productShelfLife = productShelfLife;
	}

	public String getProductStatus() {
		return productStatus;
	}

	public void setProductStatus(String productStatus) {
		this.productStatus = productStatus;
	}

	@Override
	public String toString() {
		return "Product [idProduct=" + idProduct + ", productSpecification=" + productSpecification
				+ ", productQuantity=" + productQuantity + ", productProductionDate=" + productProductionDate
				+ ", productShelfLife=" + productShelfLife + ", productStatus=" + productStatus + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idProduct == null) ? 0 : idProduct.hashCode());
		result = prime * result + ((productProductionDate == null) ? 0 : productProductionDate.hashCode());
		result = prime * result + ((productQuantity == null) ? 0 : productQuantity.hashCode());
		result = prime * result + ((productShelfLife == null) ? 0 : productShelfLife.hashCode());
		result = prime * result + ((productSpecification == null) ? 0 : productSpecification.hashCode());
		result = prime * result + ((productStatus == null) ? 0 : productStatus.hashCode());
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
		Product other = (Product) obj;
		if (idProduct == null) {
			if (other.idProduct != null)
				return false;
		} else if (!idProduct.equals(other.idProduct))
			return false;
		if (productProductionDate == null) {
			if (other.productProductionDate != null)
				return false;
		} else if (!productProductionDate.equals(other.productProductionDate))
			return false;
		if (productQuantity == null) {
			if (other.productQuantity != null)
				return false;
		} else if (!productQuantity.equals(other.productQuantity))
			return false;
		if (productShelfLife == null) {
			if (other.productShelfLife != null)
				return false;
		} else if (!productShelfLife.equals(other.productShelfLife))
			return false;
		if (productSpecification == null) {
			if (other.productSpecification != null)
				return false;
		} else if (!productSpecification.equals(other.productSpecification))
			return false;
		if (productStatus == null) {
			if (other.productStatus != null)
				return false;
		} else if (!productStatus.equals(other.productStatus))
			return false;
		return true;
	}
	
	
}
