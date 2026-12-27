import leetcode.easy.SolutionEasy;
import leetcode.medium.SolutionMedium;

void main() {

    // solution easy soal
    SolutionEasy se = new SolutionEasy();
    int[] numbs = {2,7,11,15};
    int target = 9;
    System.out.println(Arrays.toString(se.twoSumBruteForce(numbs, target)));
    System.out.println(Arrays.toString(se.twoSumHashMap(numbs, target)));


    // solution medium
    SolutionMedium sm = new SolutionMedium();
    // Divide Two Integers
    sm.divide(10, 3);
    sm.divide(7, -3);
    sm.divide(1, -1);
    sm.divide(-1, -1);
    sm.divide(2147483647, -1);

}