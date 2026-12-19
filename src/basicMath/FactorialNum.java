package basicMath;

import java.util.stream.LongStream;

public class FactorialNum {

    public static void main() {
        int num = 5;

        long factorial = LongStream.rangeClosed(1, num)
                .reduce(1, (a, b) -> a * b);

        System.out.println(factorial);

    }

}
