package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.Kiwifruit;

public interface KiwifruitDAO {
	public boolean addKiwifruit(Kiwifruit kiwifruit);
	
	public boolean removeKiwifruit(String kiwifruitId);
	
	public boolean modifyKiwifruit(Kiwifruit kiwifruit);
	
	public Kiwifruit findKiwifruit(String kiwifruitId);
	public List<Kiwifruit> findKiwifruit(Kiwifruit kiwifruit);
}
