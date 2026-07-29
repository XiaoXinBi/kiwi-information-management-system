package com.km.framework.model.entity;

public class TransportOrder {
	private String orderId = null;
	private String orderStartLocation = null;
	private String orderDestination = null;
	private String orderTransportTime = null;
	private String orderTransportProgress = null;
	private String orderTransportCost = null;
	private String orderStatus = null;
	
	public TransportOrder() {
		// TODO Auto-generated constructor stub
	}
	public TransportOrder(String orderStartLocation, String orderDestination, String orderStatus) {
		this.orderStartLocation = orderStartLocation;
		this.orderDestination = orderDestination;
		this.orderStatus = orderStatus;
	}
	public TransportOrder(String orderId, String orderStartLocation, String orderDestination, String orderTransportTime) {
		this.orderId = orderId;
		this.orderStartLocation = orderStartLocation;
		this.orderDestination = orderDestination;
		this.orderTransportTime = orderTransportTime;
	}
	public TransportOrder(String orderId, String orderStartLocation, String orderDestination, String orderTransportTime,
			String orderTransportProgress, String orderTransportCost, String orderStatus) {
		this.orderId = orderId;
		this.orderStartLocation = orderStartLocation;
		this.orderDestination = orderDestination;
		this.orderTransportTime = orderTransportTime;
		this.orderTransportProgress = orderTransportProgress;
		this.orderTransportCost = orderTransportCost;
		this.orderStatus = orderStatus;
	}
	
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getOrderStartLocation() {
		return orderStartLocation;
	}
	public void setOrderStartLocation(String orderStartLocation) {
		this.orderStartLocation = orderStartLocation;
	}
	public String getOrderDestination() {
		return orderDestination;
	}
	public void setOrderDestination(String orderDestination) {
		this.orderDestination = orderDestination;
	}
	public String getOrderTransportTime() {
		return orderTransportTime;
	}
	public void setOrderTransportTime(String orderTransportTime) {
		this.orderTransportTime = orderTransportTime;
	}
	public String getOrderTransportProgress() {
		return orderTransportProgress;
	}
	public void setOrderTransportProgress(String orderTransportProgress) {
		this.orderTransportProgress = orderTransportProgress;
	}
	public String getOrderTransportCost() {
		return orderTransportCost;
	}
	public void setOrderTransportCost(String orderTransportCost) {
		this.orderTransportCost = orderTransportCost;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	
	@Override
	public String toString() {
		return "TransportOrder [orderId=" + orderId + ", orderStartLocation=" + orderStartLocation
				+ ", orderDestination=" + orderDestination + ", orderTransportTime=" + orderTransportTime
				+ ", orderTransportProgress=" + orderTransportProgress + ", orderTransportCost=" + orderTransportCost
				+ ", orderStatus=" + orderStatus + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((orderDestination == null) ? 0 : orderDestination.hashCode());
		result = prime * result + ((orderId == null) ? 0 : orderId.hashCode());
		result = prime * result + ((orderStartLocation == null) ? 0 : orderStartLocation.hashCode());
		result = prime * result + ((orderStatus == null) ? 0 : orderStatus.hashCode());
		result = prime * result + ((orderTransportCost == null) ? 0 : orderTransportCost.hashCode());
		result = prime * result + ((orderTransportProgress == null) ? 0 : orderTransportProgress.hashCode());
		result = prime * result + ((orderTransportTime == null) ? 0 : orderTransportTime.hashCode());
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
		TransportOrder other = (TransportOrder) obj;
		if (orderDestination == null) {
			if (other.orderDestination != null)
				return false;
		} else if (!orderDestination.equals(other.orderDestination))
			return false;
		if (orderId == null) {
			if (other.orderId != null)
				return false;
		} else if (!orderId.equals(other.orderId))
			return false;
		if (orderStartLocation == null) {
			if (other.orderStartLocation != null)
				return false;
		} else if (!orderStartLocation.equals(other.orderStartLocation))
			return false;
		if (orderStatus == null) {
			if (other.orderStatus != null)
				return false;
		} else if (!orderStatus.equals(other.orderStatus))
			return false;
		if (orderTransportCost == null) {
			if (other.orderTransportCost != null)
				return false;
		} else if (!orderTransportCost.equals(other.orderTransportCost))
			return false;
		if (orderTransportProgress == null) {
			if (other.orderTransportProgress != null)
				return false;
		} else if (!orderTransportProgress.equals(other.orderTransportProgress))
			return false;
		if (orderTransportTime == null) {
			if (other.orderTransportTime != null)
				return false;
		} else if (!orderTransportTime.equals(other.orderTransportTime))
			return false;
		return true;
	}
}
