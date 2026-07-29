package com.km.framework.model.entity;

public class SpecialOrchard {
	private Orchard orchard = null;
	private Land land = null;
	private PlantingRecord plantingRecord = null;
	private Kiwifruit kiwifruit = null;
	
	public SpecialOrchard() {
		// TODO Auto-generated constructor stub
	}
	public SpecialOrchard(Orchard orchard, Land land, PlantingRecord plantingRecord, Kiwifruit kiwifruit) {
		this.orchard = orchard;
		this.land = land;
		this.plantingRecord = plantingRecord;
		this.kiwifruit = kiwifruit;
	}
	
	public Orchard getOrchard() {
		return orchard;
	}
	public void setOrchard(Orchard orchard) {
		this.orchard = orchard;
	}
	public Land getLand() {
		return land;
	}
	public void setLand(Land land) {
		this.land = land;
	}
	public PlantingRecord getPlantingRecord() {
		return plantingRecord;
	}
	public void setPlantingRecord(PlantingRecord plantingRecord) {
		this.plantingRecord = plantingRecord;
	}
	public Kiwifruit getKiwifruit() {
		return kiwifruit;
	}
	public void setKiwifruit(Kiwifruit kiwifruit) {
		this.kiwifruit = kiwifruit;
	}
}
