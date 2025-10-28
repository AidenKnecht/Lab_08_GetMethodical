import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // SSN Pattern
        String ssnPattern = "^\\d{3}-\\d{2}-\\d{4}$";
        String ssn = SafeInput.getRegExString(in, "Enter your SSN (###-##-####)", ssnPattern);
        System.out.println("SSN entered: " + ssn);

        // UC M Number Pattern
        String mNumPattern = "^(M|m)\\d{5}$";
        String mNum = SafeInput.getRegExString(in, "Enter your UC M number (M#####)", mNumPattern);
        System.out.println("M number entered: " + mNum);

        // Menu Choice Pattern
        String menuPattern = "^[OoSsVvQq]$";
        String menuChoice = SafeInput.getRegExString(in, "Enter your menu choice (O, S, V, Q)", menuPattern);
        System.out.println("Menu choice entered: " + menuChoice);
    }
}