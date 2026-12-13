import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();

        int a = B % 10;
        int b = B / 10 % 10;
        int c = B / 100;

        int x = A * a;
        int y = A * b;
        int z = A * c;
        int sum = x + (y * 10) + (z * 100);

        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(sum);
    }
}