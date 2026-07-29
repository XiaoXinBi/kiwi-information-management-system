package com.km.framework.model.entity;

public class RawMaterial {
	private String idRawMaterial = null;
	private String rawMaterialSource = null;
	private String rawMaterialVariety = null;
	
	public RawMaterial() {
		// TODO Auto-generated constructor stub
	}

	public RawMaterial(String idRawMaterial, String rawMaterialSource, String rawMaterialVariety) {
		this.idRawMaterial = idRawMaterial;
		this.rawMaterialSource = rawMaterialSource;
		this.rawMaterialVariety = rawMaterialVariety;
	}

	public String getIdRawMaterial() {
		return idRawMaterial;
	}

	public void setIdRawMaterial(String idRawMaterial) {
		this.idRawMaterial = idRawMaterial;
	}

	public String getRawMaterialSource() {
		return rawMaterialSource;
	}

	public void setRawMaterialSource(String rawMaterialSource) {
		this.rawMaterialSource = rawMaterialSource;
	}

	public String getRawMaterialVariety() {
		return rawMaterialVariety;
	}

	public void setRawMaterialVariety(String rawMaterialVariety) {
		this.rawMaterialVariety = rawMaterialVariety;
	}

	@Override
	public String toString() {
		return "RawMaterial [idRawMaterial=" + idRawMaterial + ", rawMaterialSource=" + rawMaterialSource
				+ ", rawMaterialVariety=" + rawMaterialVariety + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idRawMaterial == null) ? 0 : idRawMaterial.hashCode());
		result = prime * result + ((rawMaterialSource == null) ? 0 : rawMaterialSource.hashCode());
		result = prime * result + ((rawMaterialVariety == null) ? 0 : rawMaterialVariety.hashCode());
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
		RawMaterial other = (RawMaterial) obj;
		if (idRawMaterial == null) {
			if (other.idRawMaterial != null)
				return false;
		} else if (!idRawMaterial.equals(other.idRawMaterial))
			return false;
		if (rawMaterialSource == null) {
			if (other.rawMaterialSource != null)
				return false;
		} else if (!rawMaterialSource.equals(other.rawMaterialSource))
			return false;
		if (rawMaterialVariety == null) {
			if (other.rawMaterialVariety != null)
				return false;
		} else if (!rawMaterialVariety.equals(other.rawMaterialVariety))
			return false;
		return true;
	}
	
	
}
	