package basic;
//constructor 

//class c1{
//	
//	//non-parameterized constructor
//	c1(){
//		System.out.println("hi i'm c1 constructor");
//	}
//	static int a;
//	static int b;
//	
//	//parameterized constructor
//	c1(int a , int b){
//		System.out.println("Hi i'm c1 constructor 2");
//		this.a = a;
//		this.b = b;
//	}
//	int add() {
//		return a+b;
//	}
//	int sub() {
//		return a-b;
//	}
//	int mul() {
//		return a*b;
//	}
//	int div() {
//		return a/b;
//	}
//}
//
//class c2 extends c1{
//	c2(){
////		super(); // constructor chaining
//		super(10, 82);
//		super.a=90;
//		super.b=90;
//		System.out.println("hi i'm c2 constructor");
//	}
//	
//}
//
//public class cons {
//
//	public static void main(String[] args) {
//		
//		c1 c = new c1(10,20);
//		System.out.println(c.add());
//		System.out.println(c.sub());
//		System.out.println(c.mul());
//		System.out.println(c.div());
//		
//		c2 cc = new c2();
//		System.out.println(c.add());
//		System.out.println(c.sub());
//		System.out.println(c.mul());
//		System.out.println(c.div());
//		
//
//	}
//
//}

//encapsulation

//class c1{
////	static int a = 10;
////	static int b = 20;
////	private int e = 10;
//	
//	private static String un;
//	private static int pwd;
//	//setter using constructor
//	c1(String u , int p){
//		this.un = u;
//		 this.pwd = p;
//	}
//	
//	//setter using method
//	void setDetails(String u , int p) {
//		 this.un = u;
//		 this.pwd = p;
//	}
//	
//	//getter for username
//	String getUn() {
//		return this.un;
//	}
//	
//	//getter for password
//	int getPwd() {
//		return this.pwd;
//	}	
//}
//public class cons {
//	public static void main(String[] args) {
//		c1 c = new c1("Hari",9090);
//		System.out.println(c.getUn());
//		System.out.println(c.getPwd());
//		
//		c.setDetails("Mounika", 1234);
//		System.out.println(c.getUn());
//		System.out.println(c.getPwd());
//		
////		System.out.println(c.a);
////		System.out.println(c.b);
//		
//	}
//}








class Test{
	static int a,b;
	int c,d;
	static {
		System.out.println("static block");
	}
	{
		System.out.println("instance block");
	}
	static void fun1() {
		System.out.println("static method");
		System.out.println(a);
		System.out.println(b);
	}
	void fun2() {
		System.out.println("instance method");
	}
}

public class cons{
	public static void main(String[] args) {
		Test.fun1();
		Test t = new Test();
		t.fun2();
	}
}



















