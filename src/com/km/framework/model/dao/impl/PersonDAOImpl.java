package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.PersonDAO;
import com.km.framework.model.entity.Person;
import com.km.framework.model.util.DBUtil;

public class PersonDAOImpl implements PersonDAO {

	@Override
	public boolean addPerson(Person person) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into person(id_person, person_phone) values('" + person.getIdPerson() + "','" + person.getPersonPhone() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removePerson(String idPerson) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from person where id_person = '" + idPerson + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifyPerson(Person person) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update person set person_phone = '" + person.getPersonPhone() + "' where id_person = '" + person.getIdPerson() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public Person findPersonById(String idPerson) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from person where id_person = '" + idPerson + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Person p = new Person();
				p.setIdPerson(rs.getString("id_person"));
				p.setPersonPhone(rs.getString("person_phone"));
				return p;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Person findPersonByPhone(String personPhone) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from person where person_phone = '" + personPhone + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Person p = new Person();
				p.setIdPerson(rs.getString("id_person"));
				p.setPersonPhone(rs.getString("person_phone"));
				return p;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Person> findPerson(Person person) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from person where 1=1 ";
		if(person.getIdPerson()!=null && person.getIdPerson().length()>0) {
			sql += "and id_person like '%"+person.getIdPerson()+"%' ";
		}
		List<Person> list = new ArrayList<>();
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				Person p = new Person();
				p.setIdPerson(rs.getString("id_person"));
				p.setPersonPhone(rs.getString("person_phone"));
				list.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}