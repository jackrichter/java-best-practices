package datatypes.identifiers;

import java.util.Random;
import java.util.UUID;

/// # ***It's better to use UUID and Strings for generating unique identifiers***
public class IdentifiersSample {

    public static void main(String[] args) {

        System.out.println("-- BAD PRACTICE --");
        badPractice();
        System.out.println("-- GOOD PRACTICE --");
        goodPractice();
    }

    public static void badPractice() {
        long policyNumber = 456780532;
        int newBusinessId = new Random().nextInt();

        System.out.println("For policy no: " + policyNumber +
                " we have generated a new id: " + newBusinessId);
    }

    public static void goodPractice() {
        String policyNumber = "456780532";
        UUID newBusinessId = UUID.randomUUID();

        System.out.println("For policy no: " + policyNumber +
                " we have generated a new id: " + newBusinessId);
    }
}
