// Calculator.java
class Calculator {

    // 기본 생성자
    Calculator() { }

    // 사칙연산 메소드
    public int Plus(int a, int b) {
        return a + b;
    }

    public int Minus(int a, int b) {
        return a - b;
    }

    public int Multiple(int a, int b) {
        return a * b;
    }

    public double Divide(int a, int b) {
        if (b == 0) {
            System.out.println("0으로 나눌 수 없습니다.");
            return 0;
        }
        return (double) a / b;
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        Calculator myCal = new Calculator();
        int a = 5, b = 7;

        System.out.println("Plus: " + myCal.Plus(a, b));
        System.out.println("Minus: " + myCal.Minus(a, b));
        System.out.println("Multiple: " + myCal.Multiple(a, b));
        System.out.println("Divide: " + myCal.Divide(a, b));
    }
}
