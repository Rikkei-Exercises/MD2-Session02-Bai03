import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào số nguyên N: ");
        int n = Integer.parseInt(sc.nextLine());
        int sum = 0;
        if (n < 0){
            n = Math.abs(n);
        }

        do {
            int digit = n % 10;
            n /= 10;
            sum += digit;
        } while (n > 0);
        System.out.println("Tổng các chữ số là: " + sum);
    }
}