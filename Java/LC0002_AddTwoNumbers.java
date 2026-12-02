/*
2. Add Two Numbers
Medium
Topics
premium lock icon
Companies

You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

Example 1:

Input: l1 = [2,4,3], l2 = [5,6,4]
Output: [7,0,8]
Explanation: 342 + 465 = 807.

Example 2:

Input: l1 = [0], l2 = [0]
Output: [0]

Example 3:

Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
Output: [8,9,9,9,0,0,0,1]

Constraints:

The number of nodes in each linked list is in the range [1, 100].
0 <= Node.val <= 9
It is guaranteed that the list represents a number that does not have leading zeros.
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LC0002_AddTwoNumbers {

    public static int[] example1() {
        int[] l1 = { 2, 4, 3 };
        int[] l2 = { 5, 6, 4 };
//        int[] output = { 7, 0, 8 };

        List<Integer> result = new ArrayList<>();
        int firstArray = 0;
        int secondArray = 0;
        int regrouping = 0;

        while (firstArray < l1.length || secondArray < l2.length || regrouping > 0) {
            int sum = regrouping;
            if (firstArray < l1.length) sum += l1[firstArray++];
            if (secondArray < l2.length) sum += l2[secondArray++];

            result.add(sum % 10);
            regrouping = sum / 10;
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public static int[] example2() {
        int[] l1 = { 0 };
        int[] l2 = { 0 };
//        int[] output = { 0 };

        List<Integer> result = new ArrayList<>();
        int firstArray = 0;
        int secondArray = 0;
        int regrouping = 0;

        while (firstArray < l1.length || secondArray < l2.length || regrouping > 0) {
            int sum = regrouping;
            if (firstArray < l1.length) sum += l1[firstArray++];
            if (secondArray < l2.length) sum += l2[secondArray++];

            result.add(sum % 10);
            regrouping = sum / 10;
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public static int[] example3() {
        int[] l1 = { 9, 9, 9, 9, 9, 9, 9 };
        int[] l2 = { 9, 9, 9, 9 };
//        int[] output = { 8, 9, 9, 9, 0, 0, 0, 1 };

        List<Integer> result = new ArrayList<>();
        int firstArray = 0;
        int secondArray = 0;
        int regrouping = 0;

        while (firstArray < l1.length || secondArray < l2.length || regrouping > 0) {
            int sum = regrouping;
            if (firstArray < l1.length) sum += l1[firstArray++];
            if (secondArray < l2.length) sum += l2[secondArray++];

            result.add(sum % 10);
            regrouping = sum / 10;
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(example1()));
        System.out.println(Arrays.toString(example2()));
        System.out.println(Arrays.toString(example3()));
    }
}
