import java.util.Scanner;

public class condition_if {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("How old are you?");
        int age = scanner.nextInt();
        scanner.close();

        if (age > 18){
            System.out.println("You can go to university Descomplica in Brazil");
        }else {
            System.out.println("Im so sorry, for now, study hard until reach 18 years old");
        }
    }
}
