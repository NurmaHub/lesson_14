package task;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Practic {
    public static void main(String[] args) {
        //int[] nums = {1, 3, 5, 4, 2};
        int[] nums = {1, 1};
        int k = 0;
        System.out.println(hasPairWithDiff(nums, k));

    }

    public static boolean hasPairWithDiff(int[] nums, int k) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (i != j && nums[i] - nums[j] == k) {
                    return true;
                }
            }
        }
        return false;
    }
//        Set<Integer> set = new HashSet<>();
//        for (int num:nums){
//            if (set.contains(num+k) || set.contains(num-k)){
//                return true;
//            }
//            set.add(num);
//        }
//        return false;
//    }

}

//public static boolean hasPairWithDiff(int[] nums, int k) {
//        for (int i = 0; i < nums.length; i++){
//            for (int j = 0; j<nums.length; j++){
//                if (i == j) continue;
//                if (nums[i] - nums[j] == k ){
//                    return true;
//                }
//            }
//        }
//        return false;
//    }


//        while (fast < nums.length) {
//            if (nums[fast] - nums[slow] == k && nums[fast] - nums[slow] == -k) {
//                return true;
//            }else {
//                fast++;
//            }
//        }

//String word = "aaabbc";
//        String encrypt = wordToEncrypt(word);
//
//        System.out.println(word + " -> " + encrypt);
//    }
//
//    public static String wordToEncrypt(String word) {
//        String result = "";
//        int count = 1;
//        for (int i = 0; i < word.length() - 1; i++) {
//            if (word.charAt(i) == word.charAt(i + 1)) {
//                count++;
//            } else {
//                result += word.charAt(i) + "" + count;
//                count = 1;
//            }
//        }
//
//        result += word.charAt(word.length() - 1) + "" + count;
//        return result;

//        int[] nums = {1, 1, 1, 2, 2, 2, 2, 2, 3, 3};
//        int result = longestStreak(nums) + 1;
//        System.out.println(Arrays.toString(nums) + " -> " + result);
//
//
//    }
//
//    public static int longestStreak(int[] nums) {
//        int currentSeries = 0;
//        int finalSeries = 0;
//
//        for (int i = 0; i < nums.length - 1; i++) {
//            if (nums[i] == nums[i + 1]) {
//                currentSeries++;
//                if (currentSeries>finalSeries){
//                    finalSeries = currentSeries;
//                }
//            } else {
//                currentSeries = 0;
//            }
//        }
//        return finalSeries;


//
//int bestSeries(int goalByStepsPerDay) {
//    int currentSeries = 0;
//    int finalSeries = 0;
//    for (int i = 0; i < days.length; i++) {
//        if (days[i] >= goalByStepsPerDay ) {
//            currentSeries++;
//            if (currentSeries > finalSeries){
//                finalSeries = currentSeries;
//            }
//        }else {
//            currentSeries = 0;
//        }
//    }
//    return finalSeries;
//}


//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Введите число: ");
//        int n = scanner.nextInt();
//        int count = 0;
//
//
//        while (n > 0) {
//            System.out.print(n + " → ");
//            if (n % 2 == 0) {
//                n /= 2;
//            } else {
//                n -= 1;
//            }
//            count++;
//        }
//        System.out.println(0);
//        System.out.println("минимальное количество шагов: " + count);