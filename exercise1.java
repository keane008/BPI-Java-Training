package exercise1;

public class exercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car carObject1 = new Car();
		carObject1.brand = "Honda";
		carObject1.model = "Civic Rs";
		carObject1.year = 2025;
		carObject1.color = "Blue";	
		
		carObject1.displayCarInfo();
		Car carObject2 = new Car("Mitsubishi","Lancer",2021,"Pearl White");
		carObject2.displayCarInfo();
	} 

}
