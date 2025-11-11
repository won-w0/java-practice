package Helloworld;

import java.io.Serializable;

public class Customer implements Serializable {  
	 
	private static final long serialVersionUID = 3298665960558964990L;

	
	
	
	private String name;
	private int age;
	private String email;
	private String tel;

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTel() {
		return tel;
	}
	public void setTel(String tel) {
		this.tel = tel;
	}
	
	@Override
	public String toString() {
		return "Customer [name=" + name + ", age=" + age + ", email=" + email + ", tel=" + tel + "]";
	}
	
	public Customer(String name, int age, String email, String tel) {
		super();
		this.name = name;
		this.age = age;
		this.email = email;
		this.tel = tel;
	}
	
	public Customer() {}
}
