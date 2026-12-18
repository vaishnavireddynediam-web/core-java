package svpe;
interface Calsi1{
	double add();
	double sub();
	double mul();
}
class Vaishu implements Calsi1{
	public double add(double a,double b) {
		return a+b;
	}
	public double sub(double a,double b) {
		return a-b;
	}
	public double mul(double a,double b) {
		return a*b;
	}
	public double add() {
		return 0;
	}
	public double sub() {
		return 0;
    }
	public double mul() {
		return 0;
	}
}
public class Calci {
public static void main (String[] args) {
	Vaishu v=new Vaishu();
	System.out.println(v.add(10,50));
	System.out.println(v.sub(10,20));
	System.out.println(v.mul(30,20));
}
}
