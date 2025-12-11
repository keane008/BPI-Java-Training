package seatwork6;

public class MainApplication {

	public static void main(String[] args) {
		Vehicle car = new Car(4,"Toyota");
		Vehicle truck = new Truck(6,"Ford");
		
		car.startEngine();
		car.refuel();
		
		System.out.println("---------------------");
		
		truck.startEngine();
		truck.refuel();
		
		System.out.println("---------------------");
		
		car.destroy();
		truck.destroy();
		
		
	}
	public void destroyVehicle(Vehicle vehicle) {
		vehicle.destroy();
	}

}
