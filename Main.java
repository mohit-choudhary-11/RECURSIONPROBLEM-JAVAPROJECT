import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Recursion Lab =====");
            System.out.println("1. Print 1 to N");
            System.out.println("2. Print N to 1");
            System.out.println("3. Factorial");
            System.out.println("4. Sum of N");
            System.out.println("0. Exit");
            System.out.print("Apna choice likho: ");

            int choice = sc.nextInt();
            if (choice == 0) break;

            System.out.print("n ki value likho: ");
            int n = sc.nextInt();

            switch (choice) {
                case 1: RecursionProblems.print1toN(n); System.out.println(); break;
                case 2: RecursionProblems.printNto1(n); System.out.println(); break;
                case 3: System.out.println("Factorial = " + RecursionProblems.factorial(n)); break;
                case 4: System.out.println("Sum = " + RecursionProblems.sum(n)); break;
                default: System.out.println("Galat choice hai");
            }
        }
        System.out.println("Bye!");
        sc.close();
    }
}