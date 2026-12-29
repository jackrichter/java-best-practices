package datatypes.primitives;

/// # ***Use primitives where possible. Box types hinders performance because of boxing and unboxing. They can also cause NullPointerException if uninitialized.***
public class PrimitivesSample {

    static Integer internalNumber;      // Not initialized => null

    public static void main(String[] args) {

//        badPracticeNulls();     // Causes NullPointerException

        System.out.println("-- BAD PRACTICE --");
        long startTime = System.currentTimeMillis();
        badPracticePerformance();           // 45 ms
        System.out.println("Time spent in ms: " + (System.currentTimeMillis() - startTime));

        System.out.println("\n-- GOOD PRACTICE --");
        startTime = System.currentTimeMillis();
        goodPracticePerformance();          // 5 ms
        System.out.println("Time spent in ms: " + (System.currentTimeMillis() - startTime));
    }

    private static void badPracticeNulls() {
        if (internalNumber == 108) {
            System.out.println("The internal number is 108!");      // NullPointerException
        }
    }

    private static void badPracticePerformance() {
        Integer sum = 0;
        for (int i = 0; i < 10_000_000; i++) {
            sum += i;
        }
        System.out.println("Final number: " + sum);
    }

    private static void goodPracticePerformance() {
        int sum = 0;
        for (int i = 0; i < 10_000_000; i++) {
            sum += i;
        }
        System.out.println("Final number: " + sum);
    }

    private static boolean areEqual(int a) {
        return a == 42;
    }
}
