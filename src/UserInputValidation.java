import java.util.Scanner;

public class UserInputValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String pin;

        do {
            System.out.print("Enter a 4-digit PIN: ");
            pin = sc.nextLine();
            if(pin.length()!=4) {
            	System.out.println("Invalid pin...Please enter a 4 digit valid pin");
            }
        } while (pin.length() != 4);

        System.out.println("PIN Setup Successful");
        
    }
}
