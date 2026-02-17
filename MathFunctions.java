import java.util.Scanner;

public class MathFunctions {
    int add(int a, int b){ return a+b; }

    int sum(int a, int b){ return a-b;}

    int multiply(int a, int b){ return a*b; }

    int div(int a, int b){ return a/b; }

    int abs(int c){ return Math.abs(c); }

    int pow(int d){ return d*d; }

    public static void main(String[] args){
        MathFunctions math = new MathFunctions();
        Scanner few = new Scanner(System.in);

        System.out.println("Butun son kiriting");
        System.out.print("a: ");
        int a = few.nextInt();
        System.out.print("b: ");
        int b = few.nextInt();
        System.out.print("c: ");
        int c = few.nextInt();
        System.out.print("d: ");
        int d = few.nextInt();
        
        System.out.println("a+b: " + math.add(a, b));
        System.out.println("a-b: " + math.sum(a, b));
        System.out.println("a*b: " + math.multiply(a, b));
        System.out.println("a/b" + math.div(a, b));
        System.out.println("|c|: " + math.abs(c));
        System.out.println("d sonning kvadrati: " + math.pow(d));
    }
}
