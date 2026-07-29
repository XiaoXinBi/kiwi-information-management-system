package com.km.framework.model.entity;

public class RevenueSettlement {
	private String idRevenueSettlement = null;
	private String orderId = null;
	private String revenueAmount = null;
	private String revenueRecordStatus = null;
	
	public RevenueSettlement() {
		// TODO Auto-generated constructor stub
	}

	public RevenueSettlement(String idRevenueSettlement, String orderId, String revenueAmount,
			String revenueRecordStatus) {
		this.idRevenueSettlement = idRevenueSettlement;
		this.orderId = orderId;
		this.revenueAmount = revenueAmount;
		this.revenueRecordStatus = revenueRecordStatus;
	}

	public String getIdRevenueSettlement() {
		return idRevenueSettlement;
	}

	public void setIdRevenueSettlement(String idRevenueSettlement) {
		this.idRevenueSettlement = idRevenueSettlement;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getRevenueAmount() {
		return revenueAmount;
	}

	public void setRevenueAmount(String revenueAmount) {
		this.revenueAmount = revenueAmount;
	}

	public String getRevenueRecordStatus() {
		return revenueRecordStatus;
	}

	public void setRevenueRecordStatus(String revenueRecordStatus) {
		this.revenueRecordStatus = revenueRecordStatus;
	}

	@Override
	public String toString() {
		return "RevenueSettlement [idRevenueSettlement=" + idRevenueSettlement + ", orderId=" + orderId
				+ ", revenueAmount=" + revenueAmount + ", revenueRecordStatus=" + revenueRecordStatus + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idRevenueSettlement == null) ? 0 : idRevenueSettlement.hashCode());
		result = prime * result + ((orderId == null) ? 0 : orderId.hashCode());
		result = prime * result + ((revenueAmount == null) ? 0 : revenueAmount.hashCode());
		result = prime * result + ((revenueRecordStatus == null) ? 0 : revenueRecordStatus.hashCode());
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
		RevenueSettlement other = (RevenueSettlement) obj;
		if (idRevenueSettlement == null) {
			if (other.idRevenueSettlement != null)
				return false;
		} else if (!idRevenueSettlement.equals(other.idRevenueSettlement))
			return false;
		if (orderId == null) {
			if (other.orderId != null)
				return false;
		} else if (!orderId.equals(other.orderId))
			return false;
		if (revenueAmount == null) {
			if (other.revenueAmount != null)
				return false;
		} else if (!revenueAmount.equals(other.revenueAmount))
			return false;
		if (revenueRecordStatus == null) {
			if (other.revenueRecordStatus != null)
				return false;
		} else if (!revenueRecordStatus.equals(other.revenueRecordStatus))
			return false;
		return true;
	}
	
	
}
