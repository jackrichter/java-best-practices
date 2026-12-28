package datatypes.stringconcatination;

/// # ***Concatenating to many Strings leads to poor performance. Use StringBuilder, StringBuffer (Thread-Safe) or StringJoiner instead.***

public class StringConcatenationSample {

    public static void main(String[] args) {
        long startTime = 0;

        System.out.println("-- BAD PRACTICE");
        startTime = System.currentTimeMillis();
        badPractice();
        System.out.println("Bad practice took " +
                (System.currentTimeMillis() - startTime) + " milliseconds");    // 149 ms

        System.out.println("-- GOOD PRACTICE");
        startTime = System.currentTimeMillis();
        goodPractice();
        System.out.println("Good practice took " +
                (System.currentTimeMillis() - startTime) + " milliseconds");    // 2 ms
    }

    public static void badPractice() {
        String numericalSequence = "";
        for (int i = 0; i < 10_000; i++) {
            numericalSequence += i;
        }
        System.out.println(numericalSequence);
    }

    public static void goodPractice() {
        StringBuilder numericalSequence = new StringBuilder();
        for (int i = 0; i < 10_000; i++) {
            numericalSequence.append(i);
        }
        System.out.println(numericalSequence);
    }

}
