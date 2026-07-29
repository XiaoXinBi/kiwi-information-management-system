package com.km.framework.model.entity;

public class CostLinkActual {
	private String idLink = null;
	private String linkArtifical = null;
	private String linkMaterial = null;
	private String linkEquipment = null;
	
	public CostLinkActual() {
		// TODO Auto-generated constructor stub
	}

	public CostLinkActual(String idLink, String linkArtifical, String linkMaterial, String linkEquipment) {
		this.idLink = idLink;
		this.linkArtifical = linkArtifical;
		this.linkMaterial = linkMaterial;
		this.linkEquipment = linkEquipment;
	}

	public String getIdLink() {
		return idLink;
	}

	public void setIdLink(String idLink) {
		this.idLink = idLink;
	}

	public String getLinkArtifical() {
		return linkArtifical;
	}

	public void setLinkArtifical(String linkArtifical) {
		this.linkArtifical = linkArtifical;
	}

	public String getLinkMaterial() {
		return linkMaterial;
	}

	public void setLinkMaterial(String linkMaterial) {
		this.linkMaterial = linkMaterial;
	}

	public String getLinkEquipment() {
		return linkEquipment;
	}

	public void setLinkEquipment(String linkEquipment) {
		this.linkEquipment = linkEquipment;
	}

	@Override
	public String toString() {
		return "CostLinkActual [idLink=" + idLink + ", linkArtifical=" + linkArtifical + ", linkMaterial="
				+ linkMaterial + ", linkEquipment=" + linkEquipment + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idLink == null) ? 0 : idLink.hashCode());
		result = prime * result + ((linkArtifical == null) ? 0 : linkArtifical.hashCode());
		result = prime * result + ((linkEquipment == null) ? 0 : linkEquipment.hashCode());
		result = prime * result + ((linkMaterial == null) ? 0 : linkMaterial.hashCode());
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
		CostLinkActual other = (CostLinkActual) obj;
		if (idLink == null) {
			if (other.idLink != null)
				return false;
		} else if (!idLink.equals(other.idLink))
			return false;
		if (linkArtifical == null) {
			if (other.linkArtifical != null)
				return false;
		} else if (!linkArtifical.equals(other.linkArtifical))
			return false;
		if (linkEquipment == null) {
			if (other.linkEquipment != null)
				return false;
		} else if (!linkEquipment.equals(other.linkEquipment))
			return false;
		if (linkMaterial == null) {
			if (other.linkMaterial != null)
				return false;
		} else if (!linkMaterial.equals(other.linkMaterial))
			return false;
		return true;
	}
	
	
}
