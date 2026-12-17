import java.util.Scanner;
import mypack.Helper;

public class PackageDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Helper h = new Helper();
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        h.display();
        System.out.println("Hello, " + name);
    }
}
