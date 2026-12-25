import java.util.Scanner;

public class scanner {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Write your name: ");
        String name = scanner.nextLine();
        scanner.close();

        System.out.println("Your name is: "+name);
    }
}
