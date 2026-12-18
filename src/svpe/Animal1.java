package svpe;
abstract class Animal2{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}
class Pig extends Animal2{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class Rat extends Animal2{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}
public class Animal1 {
	public static void main (String[] args) {
		Pig a=new Pig();
		a.sound();
		a.eat();
		Rat c=new Rat();
		c.sound();
		c.eat();
	}
}
