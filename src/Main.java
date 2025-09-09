import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int Random1 = random.nextInt(10);
        int Random2 = random.nextInt(10);
        System.out.println("given integers:" + Random1 + "," + Random2);
        System.out.println("Please put the sum of these two numbers in:");
        int answer = scanner.nextInt();
        int sum = Random1 + Random2;
        if (answer == sum) {
            System.out.println("You are correct!");
        } else {
            System.out.println("you are Wrong!");
        }
    }
}