import java.util.Scanner;
public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter an positive integer: ");
            String n = sc.nextLine().trim();
            int a = Integer.parseInt(n);
            if (a <= 0) {
                System.out.println("Enter a positive integer.");
                sc.close();
                return;
            }

            int k = (a % 2 == 1) ? a : (a - 1);
            StringBuilder sb = new StringBuilder();
            int odd = 1;
            for (int i = 0; i < k; i++) {
                sb.append(odd);
                if (i != k - 1) sb.append(", ");
                odd += 2;
            }
            System.out.println(sb.toString());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter an integer.");
        } finally {
            sc.close();
        }
    }
}