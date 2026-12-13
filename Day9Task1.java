package javaWeekendMounika;
/*class calc{
	public void add(int a,int b) {
		System.out.println("Hi 1");
		System.out.println(a+b);
	}
	public void add(int a,int b,int c) {
		System.out.println("Hi 2");
		System.out.println(a+b+c);
	}
	public void add(int a,int b,double c) {
		System.out.println("Hi 3");
		System.out.println(a+b+c);
	}
	public void add(float a,float b,float c) {
		System.out.println("Hi 4");
		System.out.println(a+b+c);
	}
	public void add(double a,double b,double c) {
		System.out.println("Hi 5");
		System.out.println(a+b+c);
	}
}
public class poly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		calc v = new calc();
		
		v.add(10,10);
		v.add(20, 20, 20);
		v.add(20, 36, 96.98448);
		v.add(85.95F, 8146.98845f, 8458.8954f);
		v.add(1,1.98765258888,1.2567890);
	}

}*/

/*class meta2022{
	public void wp() {
		System.out.println("Message,Status,Dp,Video/Audio call");
	}
	public void insta() {
		System.out.println("Post,Reels,IG");
	}
}

class meta2026 extends meta2022{
	@Override
	public void insta() {
		System.out.println("Post,Story,Reels,Edits,Filters,Meta AI,Instants,Notes");
	}
}

public class poly {

	public static void main(String[] args) {
		meta2022 m1 = new meta2022();
		m1.insta();
		m1.wp();
		
		meta2026 m2 = new meta2026();
		m2.insta();
		m2.wp();
	}

}*/

/*
class Plane{
	void takeOff() {
		System.out.println("Plane is takeoff");
	}
	void fly() {
		System.out.println("Plane is Flying");
	}
	void land() {
		System.out.println("plane is landing");
	}
}

class CargoPlane extends Plane{
	@Override
	void fly() {
		System.out.println("CargoPlane is flying in low height");
	}
}

class PassengerPlane extends Plane{
	@Override
	void fly() {
		System.out.println("PassengerPlane is flying in average height");
	}
}

class FighterPlane extends Plane{
	@Override
	void fly() {
		System.out.println("FighterPlane is flying in higher height");
	}
}
public class poly {
	public static void planeType(Plane obj) {
		
		obj.takeOff();
		obj.fly();
		obj.land();
	}
	public static void main(String[] args) {
		
		//tight coupling
//		CargoPlane cp = new CargoPlane();
//		cp.fly();
//		cp.takeOff();
//		cp.land();
//		PassengerPlane pp = new PassengerPlane();
//		pp.fly();
//		pp.takeOff();
//		pp.land();
//		FighterPlane fp = new FighterPlane();
//		fp.fly();
//		fp.takeOff();
//		fp.land();
		
		
		//loose coupling
		
//		Plane obj ;
//		obj = new CargoPlane();
//		obj.takeOff();
//		obj.fly();
//		obj.land();
//		
//		obj = new PassengerPlane();
//		obj.takeOff();
//		obj.fly();
//		obj.land();
//		
//		obj = new FighterPlane();
//		obj.takeOff();
//		obj.fly();
//		obj.land();
		
		//reuseability by using loose coupling
		planeType(new CargoPlane());
		planeType(new PassengerPlane());
		planeType(new FighterPlane());
		
	}
}*/

abstract class validation{
	abstract void name(String name);
	abstract void phone(long num);
}
class validator1 extends validation{
	@Override
	void name(String name) {
		System.out.println("Check the given string only contains alphabets and space by using loop");
	}
	@Override
	void phone(long num) {
		System.out.println("Check the given number by length is 10");
	}
}
class validator2 extends validation{
	@Override
	void name(String name) {
		System.out.println("Check the given string only contains alphabets and space by using function");
	}
	@Override
	void phone(long num) {
		System.out.println("Check the given number by length is 10 , 1st digit should be lies b/w 9-6");
	}
}

public class poly{
	public static void main(String[] args) {
		validator1 a = new validator1() ;
		a.name("Mounika");
		a.phone(7896312540L);
		
		validator2 a1 = new validator2() ;
		a1.name("Mounika");
		a1.phone(7896312540L);
	}
}


