package com.contactjpa.contactjpa.dto;

public class ContactsDto {

	
	int Id;
	String firstname;
	String lastname;
	String address1;
	String address2;
	String city;
	String mobile;
	String email;

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public ContactsDto(int id, String firstname, String lastname, String address1, String address2, String city,
			String mobile, String email) {
		super();
		Id = id;
		this.firstname = firstname;
		this.lastname = lastname;
		this.address1 = address1;
		this.address2 = address2;
		this.city = city;
		this.mobile = mobile;
		this.email = email;
	}

	public ContactsDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "ContactsDto [Id=" + Id + ", firstname=" + firstname + ", lastname=" + lastname + ", address1="
				+ address1 + ", address2=" + address2 + ", city=" + city + ", mobile=" + mobile + ", email=" + email
				+ "]";
	}
	
}
