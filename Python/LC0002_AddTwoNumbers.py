"""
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
"""

def example_1():
    l1 = [2, 4, 3]
    l2 = [5, 6, 4]
    output = [7, 0, 8]

    first_list = 0
    second_list = 0
    regrouping = 0

    while first_list < len(l1) or second_list < len(l2) or regrouping > 0:
        sum_val = regrouping
        if first_list < len(l1):
            sum_val += l1[first_list]
            first_list += 1
        if second_list < len(l2):
            sum_val += l2[second_list]
            second_list += 1

#        regrouping = sum_val // 10

    result = l1[0] + l2[0], l1[1] + l2[1], l1[2] + l2[2]
    return result

def example_2():
    l1 = [0]
    l2 = [0]
    output = [0]
    
    first_list = 0
    second_list = 0
    regrouping = 0
    
    result = l1[0] + l2[0]
    return result

def example_3():
    l1 = [9, 9, 9, 9, 9, 9, 9]
    l2 = [9, 9, 9, 9]
    output = [8, 9, 9, 9, 0, 0, 0, 1]

    first_list = 0
    second_list = 0
    regrouping = 0

    result = l1[0] + l2[0], l1[1] + l2[1], l1[2] + l2[2], l1[3] + l2[3], l1[4], l1[5], l1[6], 1
    return result

print(example_1())
print(example_2())
print(example_3())
