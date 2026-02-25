package com.kodnest.Third;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	
	Laptop ref;
	
	void Study() {
		System.out.println("Student is studying");
	}
	
	public void useLaptop() {
		ref.work();
	}

	public Laptop getRef() {
		return ref;
	}
	@Autowired // Setter Injection
	public void setRef(Laptop ref) {
		this.ref = ref;
	}

	

}
