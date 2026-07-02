import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
/*
Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.

There is only one repeated number in nums, return this repeated number.

You must solve the problem without modifying the array nums and using only constant extra space.

1.problem understand

int a[]
return repeated array
only 1 repeated number

2. test data
postive - [1,3,4,3]
negative-
netural test

3 know to solve it? NO
loop each index with other index in linear
if match found retun that number


4 Simple techndeique brute force

[1,3,4,3]
1==3 no i =0 j=1 j++
1==4 no i=0 j= 2 j++
1==3 no i=0 j=3 j<=length
3==4 no i=1 j=2 ;j++
3==3 yes return 3

5 Pseudo co

take number array as input
create 1 for loop  assign i=0
create 1 inner for loop as sign j=i+1
compare each element with another element if i == j=i+1 return the duplicate number


 */
public class findDuplicateNumber {
    @Test
    public void test() {
        int[] nums = {7, 3, 5, 7}; // input array
        int actualOutput = findDuplicate(nums); // method call
        int expectedOutput = 7;
        Assertions.assertEquals(expectedOutput, actualOutput);
    }


        public int findDuplicate(int[] nums) {
            int result=0;
            for  (int i=0;i<nums.length;i++)  {

                for(int j =i+1 ; j<nums.length;j++) {
                    if(nums[i]==nums[j])
                    {
                        result=nums[i];
                    }
                }
            }
            return result;
        }


}





