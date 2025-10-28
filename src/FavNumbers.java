import java.util.Scanner;
public class FavNumbers {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int myInt = SafeInput.getInt(in, "Enter any integer");
        System.out.println("You entered the integer: " + myInt);

        double myDouble = SafeInput.getDouble(in, "Enter any Double");
        System.out.println("You entered the double: " + myDouble);
    }
}