package Learning;


interface calc1{
	void add();
	void sub();
	void mul();
}
interface calc2{
	void div();
	void mod();
}
interface calc3{
	void fadd();
	void fsub();
}
interface calc4 extends calc3{
	float x = 87.848f;
	float y = 7.8f;
	
	void fmul();
	void fdiv();
}
abstract class eg1 implements calc1,calc2{

	@Override
	public void add() {
		int a = 10;
		int b = 10;
		System.out.println(a+b);
	}

	@Override
	public void sub() {
		int a = 10;
		int b = 10;
		System.out.println(a-b);
	}
}

abstract class eg2 extends eg1{

	@Override
	public void mul() {
		int a = 90;
		int b = 67;
		System.out.println(a*b);
	}	
}

class eg3 extends eg2{

	@Override
	public void div() {
		int a = 9;
		int b = 9;
		System.out.println(a/b);
	}

	@Override
	public void mod() {
		int a = 90;
		int b = 9;
		System.out.println(a/b);
	}
}

class eg4 extends eg3 implements calc4{

	@Override
	public void fadd() {
		System.out.println(x+y);
	}

	@Override
	public void fsub() {
		System.out.println(x-y);
	}

	@Override
	public void fmul() {
		System.out.println(x*y);
	}

	@Override
	public void fdiv() {
		System.out.println(x/y);
	}
	
}
public class in {
	public static void main(String[] args) {
		eg3 e1 = new eg3();
		e1.add();
		e1.sub();
		e1.mul();
		e1.div();
		e1.mod();
		
		eg4 e2 = new eg4();
		e2.fadd();
		e2.fsub();
		e2.fmul();
		e2.fdiv();
	}
}
