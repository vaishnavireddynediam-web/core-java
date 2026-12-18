package svpe;

interface Animal4{
	void sound();
	void eat();
	}
class Lion implements Animal4{
	public void sound() {
		System.out.println("lion Roar");
	}
	public void eat() {
		System.out.println("lion eating biriyani");
	}
}
public class Animal3 {
	public static void main(String[] args) {
   Lion l=new Lion();
   l.sound();
   l.eat();
}
}