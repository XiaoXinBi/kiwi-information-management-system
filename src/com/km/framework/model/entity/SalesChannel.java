package com.km.framework.model.entity;

public class SalesChannel {
	private String idChannel = null;
	private String channelPriceStrategy = null;
	private String infoId = null;
	private String channelSalesData = null;
	private String channelPerformanceRank = null;
	private String channelStatus = null;
	
	public SalesChannel() {
		// TODO Auto-generated constructor stub
	}

	public SalesChannel(String idChannel, String channelPriceStrategy, String infoId, String channelSalesData,
			String channelPerformanceRank, String channelStatus) {
		this.idChannel = idChannel;
		this.channelPriceStrategy = channelPriceStrategy;
		this.infoId = infoId;
		this.channelSalesData = channelSalesData;
		this.channelPerformanceRank = channelPerformanceRank;
		this.channelStatus = channelStatus;
	}

	public String getIdChannel() {
		return idChannel;
	}

	public void setIdChannel(String idChannel) {
		this.idChannel = idChannel;
	}

	public String getChannelPriceStrategy() {
		return channelPriceStrategy;
	}

	public void setChannelPriceStrategy(String channelPriceStrategy) {
		this.channelPriceStrategy = channelPriceStrategy;
	}

	public String getInfoId() {
		return infoId;
	}

	public void setInfoId(String infoId) {
		this.infoId = infoId;
	}

	public String getChannelSalesData() {
		return channelSalesData;
	}

	public void setChannelSalesData(String channelSalesData) {
		this.channelSalesData = channelSalesData;
	}

	public String getChannelPerformanceRank() {
		return channelPerformanceRank;
	}

	public void setChannelPerformanceRank(String channelPerformanceRank) {
		this.channelPerformanceRank = channelPerformanceRank;
	}

	public String getChannelStatus() {
		return channelStatus;
	}

	public void setChannelStatus(String channelStatus) {
		this.channelStatus = channelStatus;
	}

	@Override
	public String toString() {
		return "SalesChannel [idChannel=" + idChannel + ", channelPriceStrategy=" + channelPriceStrategy + ", infoId="
				+ infoId + ", channelSalesData=" + channelSalesData + ", channelPerformanceRank="
				+ channelPerformanceRank + ", channelStatus=" + channelStatus + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((channelPerformanceRank == null) ? 0 : channelPerformanceRank.hashCode());
		result = prime * result + ((channelPriceStrategy == null) ? 0 : channelPriceStrategy.hashCode());
		result = prime * result + ((channelSalesData == null) ? 0 : channelSalesData.hashCode());
		result = prime * result + ((channelStatus == null) ? 0 : channelStatus.hashCode());
		result = prime * result + ((idChannel == null) ? 0 : idChannel.hashCode());
		result = prime * result + ((infoId == null) ? 0 : infoId.hashCode());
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
		SalesChannel other = (SalesChannel) obj;
		if (channelPerformanceRank == null) {
			if (other.channelPerformanceRank != null)
				return false;
		} else if (!channelPerformanceRank.equals(other.channelPerformanceRank))
			return false;
		if (channelPriceStrategy == null) {
			if (other.channelPriceStrategy != null)
				return false;
		} else if (!channelPriceStrategy.equals(other.channelPriceStrategy))
			return false;
		if (channelSalesData == null) {
			if (other.channelSalesData != null)
				return false;
		} else if (!channelSalesData.equals(other.channelSalesData))
			return false;
		if (channelStatus == null) {
			if (other.channelStatus != null)
				return false;
		} else if (!channelStatus.equals(other.channelStatus))
			return false;
		if (idChannel == null) {
			if (other.idChannel != null)
				return false;
		} else if (!idChannel.equals(other.idChannel))
			return false;
		if (infoId == null) {
			if (other.infoId != null)
				return false;
		} else if (!infoId.equals(other.infoId))
			return false;
		return true;
	}
	
	
}
