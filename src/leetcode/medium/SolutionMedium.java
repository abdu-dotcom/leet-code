package leetcode.medium;

public class SolutionMedium {
    public int divide(int dividend, int divisor) {
        // dividend akan dikurangin terus tetapi tidak boleh dibawah 0.

        int result = 0;
        boolean isMinusDidend = dividend < 0;
        boolean isMinusDivisor = divisor < 0;
        int valueDividend = isMinusDidend ? Math.abs(dividend) : dividend; // -1 -> 1
        int valueDivisor = isMinusDivisor ? Math.abs(divisor) : divisor; // -1 -> 1

        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        if(valueDivisor == 1){
            result = valueDividend;
        }else{
            do{
                valueDividend = valueDividend - valueDivisor;

                if(valueDividend < 0){
                    break;
                }
                result++;
            }while(valueDividend > 0);

        }

        if (isMinusDidend != isMinusDivisor) {
            return -result;
        }
        return result;
    }
}
