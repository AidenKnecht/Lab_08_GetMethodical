import java.util.Scanner;
public class DevTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String name = "";


        name = SafeInput.getNonZeroLenString(in, "Enter your name");
        System.out.println("Your name is: " + name);

        int myInt = SafeInput.getInt(in, "Enter any integer");
        System.out.println("You entered the integer: " + myInt);

        double myDouble = SafeInput.getDouble(in, "Enter any Double");
        System.out.println("You entered the double: " + myDouble);

        int rangedInt = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);
        System.out.println("You entered the ranged int: " + rangedInt);

        double rangedDouble = SafeInput.getRangedDouble(in, "Enter an item price", 0.50, 10.00);
        System.out.println("You entered the ranged double: " + rangedDouble);

        boolean confirmed = SafeInput.getYNConfirm(in, "Do you want to continue?");
        System.out.println("Your confirmation was: " + confirmed);

        String ssnPattern = "^\\d{3}-\\d{2}-\\d{4}$";
        String mySSN = SafeInput.getRegExString(in, "Enter your SSN (###-##-####)", ssnPattern);
        System.out.println("Your SSN is: " + mySSN);
    }
}

