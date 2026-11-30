package com.java;

class Device {

	private String brand;
	private double price;

	// Setters
	public void setBrand(String brand) {
		this.brand = brand;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	// Getters
	public String getBrand() {
		return brand;
	}

	public double getPrice() {
		return price;
	}

	// Display method
	public void displayDetails() {
		System.out.println("Brand: " + brand);
		System.out.println("Price: " + price);
	}
}

// Child class Laptop
class Laptop extends Device {

	private String ram;
	private String processor;

	public void setRam(String ram) {
		this.ram = ram;
	}

	public void setProcessor(String processor) {
		this.processor = processor;
	}

	public void RunIDE() {
		System.out.println("Laptop is running IDE");
	}

	public void compilecode() {
		System.out.println("Laptop is compiling code");
	}

	@Override
	public void displayDetails() {
		System.out.println("Laptop Details:");
		super.displayDetails();
		System.out.println("RAM: " + ram);
		System.out.println("Processor: " + processor);
	}
}

// Child class Mobile
class Mobile extends Device {

	private String camera;
	private String battery;

	public void setCamera(String camera) {
		this.camera = camera;
	}

	public void setBattery(String battery) {
		this.battery = battery;
	}

	public void makeCall() {
		System.out.println("Mobile is making a call");
	}

	public void takephoto() {
		System.out.println("Mobile is taking a photo");
	}

	@Override
	public void displayDetails() {
		System.out.println("Mobile Details:");
		super.displayDetails();
		System.out.println("Camera: " + camera);
		System.out.println("Battery: " + battery);
	}
}

public class Vcube {

	public static void main(String[] args) {
		Laptop l = new Laptop();

		l.setBrand("DELL");
		l.setPrice(5500);
		l.setRam("16GB");
		l.setProcessor("Intel i5");

		Mobile m = new Mobile();

		m.setBrand("Samsung");
		m.setPrice(25000);
		m.setCamera("50MP");
		m.setBattery("5000mAh");
		
		Device d;
		
		d=l;
		d.displayDetails();
		System.out.println();
		
		l.RunIDE();
		l.compilecode();
		System.out.println();
		
		d=m;
		d.displayDetails();
		System.out.println();
		
		m.takephoto();
		m.makeCall();
		

	}

}
