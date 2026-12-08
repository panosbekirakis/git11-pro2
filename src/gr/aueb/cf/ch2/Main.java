package gr.aueb.cf.ch2;

public class Main {

    public static void main(String[] args) {
        int a = 20;
        int b = 10;
        int sum = 0;
        int sub = 0;

        sum = add(a, b);
        sub = sub(a, b);

        System.out.println("Sum: " + sum);
        System.out.println("Sub: " + sub);
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;

    public static int mul(int a, int b) {
        return a * b;
    }
}
