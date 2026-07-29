package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.Aor;

public interface AorDAO {
	public boolean addAor(Aor aor);
	
	public boolean removeAor(String aorId);
	
	public boolean modifyAor(Aor aor);
	
	public Aor findAor(String aorId);
	public List<Aor> findAor(Aor aor);
}
