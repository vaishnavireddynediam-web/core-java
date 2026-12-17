package svpe;

//public class Inheritance {
      
//}
/*class A{
	void run() {
		System.out.println("running");
	}
}
class B extends A{
	void stop() {
		System.out.println("stopped");
	}
}
public class Inheritance{
	public static void main(String[] args) {
		B b=new B();
		b.run();
		b.stop();
	}
}*/
//Method overriding
/*class A{
	void run() {
		System.out.println("running");
	}
}
class B extends A{
	void run() {
		System.out.println("Dog is running");
	}
	void stop() {
		System.out.println("stopped");
	}
}
public class Inheritance{
	public static void main(String[] args) {
		B b=new B();
		b.run();
		b.stop();
	}
}*/
//Multi Level Inheritance
/*class A{
	void run() {
		System.out.println("running");
	}
}
class B extends A{
	void stop() {
		System.out.println("stopped");
	}
}
class C extends B{
	void dance() {
		System.out.println("dancing");
	}
}

public class Inheritance{
	public static void main(String[] args) {
		 C c=new C();
		   c.run();
		   c.stop();
		   c.dance();
	}
}*/
//Hirarchial inheritance
class Animal{
	void run() {
		System.out.println("running");
	}
}
class Dog extends Animal{
	void stop() {
		System.out.println("stopped");
	}
}
class Cat extends Animal{
	void dance() {
		System.out.println("dancing");
	}
}

public class Inheritance{
	public static void main(String[] args) {
		Dog d=new Dog();
		    d.stop();
		    d.run();
		 Cat c=new Cat();
		   //c.run();
		   c.dance();
	}
}


