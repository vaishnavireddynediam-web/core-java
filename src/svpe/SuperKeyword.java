package svpe;

//public class SuperKeyword {

//}
class Parent{
	int number =200;
	void show() {
		System.out.println("Parent Method");
	}
}
class Child extends Parent {
	void display() {
		System.out.println(super.number);
		super.show();
	}
}
public class SuperKeyword{
	public static void main(String[] args) {
		Child n=new Child();
		n.display();
	}
}