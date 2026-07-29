package com.km.framework.model.entity;

public class CustomerOrder {
	private String idOrder = null;
	private String kiwifruitId = null;
	private String orderDemand = null;
	private String orderDeliveryTime = null;
	private String orderQuantity = null;
	private String orderStatus = null;
	private String infoId = null;
	
	public CustomerOrder() {
		// TODO Auto-generated constructor stub
	}

	public CustomerOrder(String idOrder, String kiwifruitId, String orderDemand, String orderDeliveryTime,
			String orderQuantity, String orderStatus, String infoId) {
		this.idOrder = idOrder;
		this.kiwifruitId = kiwifruitId;
		this.orderDemand = orderDemand;
		this.orderDeliveryTime = orderDeliveryTime;
		this.orderQuantity = orderQuantity;
		this.orderStatus = orderStatus;
		this.infoId = infoId;
	}

	public String getIdOrder() {
		return idOrder;
	}

	public void setIdOrder(String idOrder) {
		this.idOrder = idOrder;
	}

	public String getKiwifruitId() {
		return kiwifruitId;
	}

	public void setKiwifruitId(String kiwifruitId) {
		this.kiwifruitId = kiwifruitId;
	}

	public String getOrderDemand() {
		return orderDemand;
	}

	public void setOrderDemand(String orderDemand) {
		this.orderDemand = orderDemand;
	}

	public String getOrderDeliveryTime() {
		return orderDeliveryTime;
	}

	public void setOrderDeliveryTime(String orderDeliveryTime) {
		this.orderDeliveryTime = orderDeliveryTime;
	}

	public String getOrderQuantity() {
		return orderQuantity;
	}

	public void setOrderQuantity(String orderQuantity) {
		this.orderQuantity = orderQuantity;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getInfoId() {
		return infoId;
	}

	public void setInfoId(String infoId) {
		this.infoId = infoId;
	}

	@Override
	public String toString() {
		return "CustomerOrder [idOrder=" + idOrder + ", kiwifruitId=" + kiwifruitId + ", orderDemand=" + orderDemand
				+ ", orderDeliveryTime=" + orderDeliveryTime + ", orderQuantity=" + orderQuantity + ", orderStatus="
				+ orderStatus + ", infoId=" + infoId + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idOrder == null) ? 0 : idOrder.hashCode());
		result = prime * result + ((infoId == null) ? 0 : infoId.hashCode());
		result = prime * result + ((kiwifruitId == null) ? 0 : kiwifruitId.hashCode());
		result = prime * result + ((orderDeliveryTime == null) ? 0 : orderDeliveryTime.hashCode());
		result = prime * result + ((orderDemand == null) ? 0 : orderDemand.hashCode());
		result = prime * result + ((orderQuantity == null) ? 0 : orderQuantity.hashCode());
		result = prime * result + ((orderStatus == null) ? 0 : orderStatus.hashCode());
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
		CustomerOrder other = (CustomerOrder) obj;
		if (idOrder == null) {
			if (other.idOrder != null)
				return false;
		} else if (!idOrder.equals(other.idOrder))
			return false;
		if (infoId == null) {
			if (other.infoId != null)
				return false;
		} else if (!infoId.equals(other.infoId))
			return false;
		if (kiwifruitId == null) {
			if (other.kiwifruitId != null)
				return false;
		} else if (!kiwifruitId.equals(other.kiwifruitId))
			return false;
		if (orderDeliveryTime == null) {
			if (other.orderDeliveryTime != null)
				return false;
		} else if (!orderDeliveryTime.equals(other.orderDeliveryTime))
			return false;
		if (orderDemand == null) {
			if (other.orderDemand != null)
				return false;
		} else if (!orderDemand.equals(other.orderDemand))
			return false;
		if (orderQuantity == null) {
			if (other.orderQuantity != null)
				return false;
		} else if (!orderQuantity.equals(other.orderQuantity))
			return false;
		if (orderStatus == null) {
			if (other.orderStatus != null)
				return false;
		} else if (!orderStatus.equals(other.orderStatus))
			return false;
		return true;
	}
	
	
}
