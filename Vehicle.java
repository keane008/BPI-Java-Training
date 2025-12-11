package seatwork6;

public abstract class Vehicle implements Refuable {
	private int numberOfWheels;
	private String brand;
	
	public Vehicle() {}
	
	public Vehicle(int numberOfWheels, String brand) {
		this.numberOfWheels = numberOfWheels;
		this.brand = brand;
	}
	
	public abstract void startEngine();

	
	public int getNumberOfWheels() {
		return numberOfWheels;
	}
	
	public void setNumberOfWheels(int numberOfWheels) {
		this.numberOfWheels = numberOfWheels;
	}
	
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public void destroy() {
		System.out.println(brand + " with " + numberOfWheels + " wheels has been destroyed!");
	}
	
	
}
