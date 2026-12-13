package org.practice.TaskManagementSystem;

import org.practice.TaskManagementSystem.observer.TaskObserver;

public class User implements TaskObserver {

	private String name;
	private String email;
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public User(String name, String email) {
		super();
		this.name = name;
		this.email = email;
	}
	@Override
	public void update(String message) {
		System.out.println("User: " + name + " received notification: " + message);
		
	}
}
