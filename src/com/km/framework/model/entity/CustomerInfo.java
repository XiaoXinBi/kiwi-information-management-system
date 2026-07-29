package com.km.framework.model.entity;

public class CustomerInfo {
	private String idInfo = null;
	private String infoTelephone = null;
	
	public CustomerInfo() {
		// TODO Auto-generated constructor stub
	}

	public CustomerInfo(String idInfo, String infoTelephone) {
		this.idInfo = idInfo;
		this.infoTelephone = infoTelephone;
	}

	public String getIdInfo() {
		return idInfo;
	}

	public void setIdInfo(String idInfo) {
		this.idInfo = idInfo;
	}

	public String getInfoTelephone() {
		return infoTelephone;
	}

	public void setInfoTelephone(String infoTelephone) {
		this.infoTelephone = infoTelephone;
	}

	@Override
	public String toString() {
		return "CustomerInfo [idInfo=" + idInfo + ", infoTelephone=" + infoTelephone + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idInfo == null) ? 0 : idInfo.hashCode());
		result = prime * result + ((infoTelephone == null) ? 0 : infoTelephone.hashCode());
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
		CustomerInfo other = (CustomerInfo) obj;
		if (idInfo == null) {
			if (other.idInfo != null)
				return false;
		} else if (!idInfo.equals(other.idInfo))
			return false;
		if (infoTelephone == null) {
			if (other.infoTelephone != null)
				return false;
		} else if (!infoTelephone.equals(other.infoTelephone))
			return false;
		return true;
	}
	
	
}
