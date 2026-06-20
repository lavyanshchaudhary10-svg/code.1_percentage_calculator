import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		System.out.print("What is your name = ");
		Scanner sc = new Scanner(System.in);
		String name = sc.next();
		System.out.println("Hellow " + name + " Welcome CBSC board percentage calculater");
			System.out.print("Pleace enter the marks obtained in Maths = ");
		float m1 = sc.nextFloat();
			System.out.print("Pleace enter the marks obtained in English = ");
		float e = sc.nextFloat(); 
			System.out.print("Pleace enter the marks obtained in Hindi = ");
		float h = sc.nextFloat();
			System.out.print("Pleace enter the marks obtained in Scince = ");
		float s = sc.nextFloat();
			System.out.print("Pleace enter the marks obtained in Art  = ");
		float m2 = sc.nextFloat();
		float sum = (m1+e+h+s+m2)/500*100; 
		if (m1<=100 && e<=100 && h<=100 && s<=100 && m2<=100){
		    System.out.print("you got " + sum +"% ");
		}
		else {
		    System.out.print(" You enter the wrong number!");
		}
	}
}
