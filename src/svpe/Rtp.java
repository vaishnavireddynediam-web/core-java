package svpe;

//public class Rtp {

//}
class Birds1{
void sound() {
	System.out.println("animal makes sound");
}
}
class Dog1 extends Birds1{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class Crow extends Birds1{
	@Override
	void sound() {
		System.out.println("Crow crows");
	}
}
public class Rtp{
	public static void main(String[] args) {
		Birds1 a;
		a=new Dog1();
		a.sound();
		a=new Crow();
		a.sound();
	}
}
