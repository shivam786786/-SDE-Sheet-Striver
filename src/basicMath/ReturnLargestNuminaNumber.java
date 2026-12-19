package basicMath;

public class ReturnLargestNuminaNumber {

    static Integer largestNumInANum(Integer num){

        int largeNum = Integer.MIN_VALUE;
        int temp = 0;
        while(num > 0){
            temp = num%10;
            largeNum = Math.max(temp, largeNum);
            num /= 10;
        }

        return largeNum;
    }
   public static void main() {
        Integer num = 876504;

       System.out.println("Largest Number is: "+largestNumInANum(num));
    }
}
