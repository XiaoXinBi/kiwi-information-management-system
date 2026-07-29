package com.km.framework.model.entity;

public class Person {
	private String idPerson = null;
	private String personPhone = null;
	
	public Person() {
		// TODO Auto-generated constructor stub
	}

	public Person(String idPerson, String personPhone) {
		this.idPerson = idPerson;
		this.personPhone = personPhone;
	}

	public String getIdPerson() {
		return idPerson;
	}

	public void setIdPerson(String idPerson) {
		this.idPerson = idPerson;
	}

	public String getPersonPhone() {
		return personPhone;
	}

	public void setPersonPhone(String personPhone) {
		this.personPhone = personPhone;
	}

	@Override
	public String toString() {
		return "Person [idPerson=" + idPerson + ", personPhone=" + personPhone + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idPerson == null) ? 0 : idPerson.hashCode());
		result = prime * result + ((personPhone == null) ? 0 : personPhone.hashCode());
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
		Person other = (Person) obj;
		if (idPerson == null) {
			if (other.idPerson != null)
				return false;
		} else if (!idPerson.equals(other.idPerson))
			return false;
		if (personPhone == null) {
			if (other.personPhone != null)
				return false;
		} else if (!personPhone.equals(other.personPhone))
			return false;
		return true;
	}
	
	
}
