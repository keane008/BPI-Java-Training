package seatwork6;

public class Car extends Vehicle {

	public Car(int numberOfWheels,String brand) {
		super(numberOfWheels,brand);
	}
	
	@Override
	public void startEngine() {
		// TODO Auto-generated method stub
		System.out.println(getBrand() + " truck with " + getNumberOfWheels() + " wheels has been started");
		
	}
	
	@Override
	public void refuel() {
		// TODO Auto-generated method stub
		System.out.println("Refueling the " + getBrand() + " Vehicle car");
		
	}

}
