package exercise1;

public class Car {
	String brand;
	String model;
	int year;
	String color;
	
	public Car() {
		// TODO Auto-generated constructor stub
		this.brand = "unknown";
		this.model = "unknown";
		this.year = 0;
		this.color = "unknown";
	}
	public Car(String brand, String model, int year, String color) {
		this.brand = brand;
		this.model = model;
		this.year  = year;
		this.color = color;
	}
	public void displayCarInfo() {
		System.out.println("Brand: " + brand);
		System.out.println("Model: " + model);
		System.out.println("Year: " + year);
		System.out.println("Color: " + color);
		System.out.println("============================");
	}
	

}
