import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class findLargestInteger {

    /*
    Given an unordered integer array find the index of the largest element in an array. You may have to return the index of last occurrence if largest element repeats

1.problem understand

input is integer
it is un order array
return index of largest element
if largest element repeats return last

2. test data

postive
{2,5,3,6,1,6}
{6,2,3,6}
negative
negative {empty array or null }
netural {3,5,4,7,2}

3 - know to solve it? NO

check given number array is null or empty

4 Simple technique brute force

min
max = 5,3,6,2,6,5,6,5,6,6,3,6,6,6


if(a[i]>a[i+1]) 2>5 ,2>3,2>6,2>1,2>6,5>3,5>6,5>1,5>6,3>6,3>1,3>6,6>1,6>6
max=a[i]
else
max=a[i+1]
-------

{6,2,3,6}

min
max = 6,6,6,

i=0 j=1 j=2,j=3
i=1 j=2 j=3
i=2 j=3

if(a[i]>a[i+1]) 6>2,6>3,6>6,2>3,2>6,3>6
max=a[i]
else
max=a[i+1]
-------------------
Pseudo code

check array is not empty or null
create 2 for loop
1st loop start with i
2nd loop start with i+1
compare 1st element with 2nd element
if 1st is greater then assign max as 1st
else assign 2nd element  as max
repeat the loop
     */

    @Test
    public void test() {
        int[] nums = {7, 3, 5, 7}; // input array
        int actualOutput = findLargestInteger(nums); // method call
        int expectedOutput = 3;
        Assertions.assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void test1() {
        int[] nums = {1,3,9,5}; // input array
        int actualOutput = findLargestInteger(nums); // method call
        int expectedOutput = 2;
        Assertions.assertEquals(expectedOutput, actualOutput);
    }


    @Test
    public void test2() {
        int[] nums = {}; // input array
        int actualOutput = findLargestInteger(nums); // method call
        int expectedOutput = 2;
        Assertions.assertEquals(expectedOutput, actualOutput);
    }

    int findLargestInteger( int[] nums){
        if (nums == null || nums.length == 0) {
            System.out.println("Array is null or empty");
            System.exit(1);
        }
    int max = 0;
    for(int i=0;i<nums.length-1;i++)
    {
        for(int j=i+1;j<=nums.length-1;j++){
            if(nums[i]>nums[j])
            {
                max=i;
            }else {
                max=j;
            }
        }
    }
        return max;
    }
}
