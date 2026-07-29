package com.km.framework.model.dao;

import java.util.List;

import com.km.framework.model.entity.Person;

public interface PersonDAO {
	public boolean addPerson(Person person);
	
	public boolean removePerson(String idPerson);
	
	public boolean modifyPerson(Person Person);
	
	public Person findPersonById(String idPerson);    //使用负责人编号查询
	public Person findPersonByPhone(String personPhone);    //使用负责人电话查询
	public List<Person> findPerson(Person Person);
}
