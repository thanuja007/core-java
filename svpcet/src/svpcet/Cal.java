package svpcet;
interface Calculate {
    double add(double a, double b);
    double sub(double a, double b);
    double mul(double a, double b);
    double div(double a, double b);
}
class Calc implements Calculate {
    public double add(double a, double b) {
        return a + b;
    }
    public double sub(double a, double b) {
        return a - b;
    }
    public double mul(double a, double b) {
        return a * b;
    }
    public double div(double a, double b) {
        return a / b;
    }
}
public class Cal {
	public static void main(String[] args) {
    	Calc c = new Calc();
    	System.out.println("Addition = " + c.add(10, 5));
    	System.out.println("Subtraction = " + c.sub(10, 5));
    	System.out.println("Multiplication = " + c.mul(10, 5));
    	System.out.println("Division = " + c.div(10, 5));
    }
}