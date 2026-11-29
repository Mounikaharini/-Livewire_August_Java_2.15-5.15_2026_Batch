package javaWeekendMounika;

import java.util.Scanner;

// ------------- class and object example -------------------

//class class1{
//	public static void hi() {
//		System.out.println("HI from class1");
//	}
//	public void hi1() {
//		System.out.println("HI from class1");
//	}
//}
//
//public class oops {
//	public static void main(String[] args) {
//		class1 c1 = new class1();
//		c1.hi();
//		c1.hi1();
//	}
//}


// ----------------------- single inheritance ------------------------

//class Parent{
//	public void method() {
//		System.out.println("Hello");
//	}
//}
//
//class Child extends Parent{
//	public void method1() {
//		System.out.println("hi");
//	}
//}

// ------------------------ Example -------------------------------

//class Calculator{
//	void add(int a , int b) {
//		System.out.println(a+b);
//	}
//	void sub(int a , int b) {
//		System.out.println(a-b);
//	}
//	void mul(int a , int b) {
//		System.out.println(a*b);
//	}
//	void div(int a , int b) {
//		System.out.println(a/b);
//	}
//}
//
//class updatedCalculator extends Calculator{
//	void mod(int a , int b) {
//		System.out.println(a%b);
//	}
//}
//public class oops {
//	public static void main(String[] args) {
//		Parent p = new Parent();
//		p.method();
//		
//		Child c = new Child();
//		c.method();
//		c.method1();
//		
//		Calculator c1 = new Calculator();
//		c1.add(10, 10);
//		c1.sub(20, 12);
//		c1.mul(2, 6);
//		c1.div(5, 3);
//		
//		updatedCalculator u1 = new updatedCalculator();
//		u1.add(10, 10);
//		u1.sub(20, 12);
//		u1.mul(2, 6);
//		u1.div(5, 3);
//		u1.mod(20, 12);
//	}
//}

// --------------------- Multi level Inheritance -------------------

//class Button{
//	void ButtonPhoneFeature() {
//		System.out.println("1.We can make call\n2.We can Message");
//	}
//}
//class SamsungPhone extends Button{
//	void AdditionalFeature1() {
//		System.out.println("1.We can you touch pad\n2.Camera availability");
//	}
//}
//class SmartPhone extends SamsungPhone{
//	void AdditionalFeature2() {
//		System.out.println("1.We can Use Internet\n2.We can use AI Tools");
//	}
//}
//public class oops {
//	public static void main(String[] args) {
//		Button b1 = new Button();
//		b1.ButtonPhoneFeature();
//		
//		SamsungPhone b2 = new SamsungPhone();
//		b2.ButtonPhoneFeature();
//		b2.AdditionalFeature1();
//		
//		SmartPhone b3 = new SmartPhone();
//		b3.ButtonPhoneFeature();
//		b3.AdditionalFeature1();
//		b3.AdditionalFeature2();
//		
//	}
//}

// ------------------------------- Hierarchical Inheritance --------------------

class vehicle{
	void purposeOfVehicle() {
		System.out.println("Travel from one place to another place quickly");
	}
}

class throughRoad extends vehicle{
	void purposeOfVehicleThroughRoad() {
		System.out.println("Peoples can travel from one place to another place quickly");
	}
	void choiceOfRoad() {
		System.out.println("Bike\nCar\nBus\nTruck\nRailway");
	}
}

class throughAir extends vehicle{
	void purposeOfVehicleThroughAir() {
		System.out.println("Peoples can travel longer distance quickly");
	}
	void choiceOfAir() {
		System.out.println("Aeroplane\nJet\nHelicopter");
	}
}

class throughWater extends vehicle{
	void purposeOfVehicleThroughWater() {
		System.out.println("Carry Heavy weights and can travel longer distance quickly");
	}
	void choiceOfWater() {
		System.out.println("Boat\nShips\nSubmarine");
	}
	
}
public class oops {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("-------  Vehicles -------");
		vehicle v1 = new vehicle();
		v1.purposeOfVehicle();
		while(true) {
			System.out.println("\nChoose The Following Option : ");
			System.out.println("1.Through Road \n2.Through Air \n3.Through Water \n4.Exit");
			System.out.println("Enter the Option (1/2/3/4):");
			int ch = s.nextInt();
			if(ch==1) {
				throughRoad t1 = new throughRoad();
				t1.purposeOfVehicleThroughRoad();
				t1.choiceOfRoad();
			}
			else if(ch==2) {
				throughAir t1 = new throughAir();
				t1.purposeOfVehicleThroughAir();
				t1.choiceOfAir();
			}
			else if(ch==3) {
				throughWater t1 = new throughWater();
				t1.purposeOfVehicleThroughWater();
				t1.choiceOfWater();
			}
			else if(ch==4) {
				break;
			}
			else {
				System.out.println("Invalid Option Choose Again !!!!\n");
			}
			
		}
	}
}


















