import java.util.Scanner;

public class for_loop {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("how much fingers you got in one hand?");
        int fingers = scanner.nextInt();
        scanner.close();

        for (int i = 1; i <= fingers; i++){
            System.out.println("counting "+i+" fingers");
        }

    }
}
