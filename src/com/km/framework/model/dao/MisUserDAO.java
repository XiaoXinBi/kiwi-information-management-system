package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.MisUser;

public interface MisUserDAO {
	public boolean addMisUser(MisUser misUser);
	
	public boolean removeMisUser(String userId);
	
	public boolean modifyMisUser(MisUser misUser);
	
	public MisUser findMisUser(String userId);
	public MisUser findMisUser(String userId, String userPwd);
	public List<MisUser> findMisUser(MisUser misUser);
}
