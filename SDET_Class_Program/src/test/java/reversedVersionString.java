import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
/*
Given a string s, return the reversed version of the string

1.problem understand

given string will have one or more words?
string meaning 1 words only ?
String will have only string not numbers


2. test data
postive - i/p abcd  o/p dcba
negative empty or null or number
netural test - tset


3 - know to solve it? NO

NO
get the input
check string is empty or not
check string has any number
take each char and get length or string and assign in last index

4 Simple technique brute force

abcd

length - 3

i=0 a
assign a to 3
i--

alternative
convert string to chat array
from last index take each char and append to string
return the final string
-------------------
Pseudo code

get input check is it string or not
check for empty or null
convert to string to char array
get length of string
take last char and assign new string
repart the same move fom last to begining index
return new string
above code not working

so move to string builder approach


code

String str ='abcd';

if(!str.matches("^[a-zA-Z]+$")
{
return
}

if(str==null ||str.isEmpty){
return
}
StringBuilder sb = new StringBuilder();
char[] ch=str.toCharArray();
lastIndex=str.length-1;
for(int i=lastIndex ; i >=0;i--){

char c = ch[i];
sb.append(c);
}
 */
public class reversedVersionString {

    @Test
    public void test1() {
       String input ="abcd";
        String actualOutput = reverseString(input); // method call
        String  expectedOutput = "dcba";
        Assertions.assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void test2() {
        String input ="";
        String actualOutput = reverseString(input); // method call

        Assertions.assertNull(actualOutput);
    }

    @Test
    public void test3() {
        String input =null;
        String actualOutput = reverseString(input); // method call
        Assertions.assertNull(actualOutput);
    }

    @Test
    public void test4() {
        String input ="ab1cd";
        String actualOutput = reverseString(input); // method call
        Assertions.assertNull(actualOutput);
    }

    String reverseString(String str) {



        if ( str == null ||!str.matches("^[a-zA-Z]+$")|| str.isEmpty()) {
            return null;
        }

        StringBuilder sb = new StringBuilder();
        char[] ch=str.toCharArray();
        int lastIndex=str.length()-1;
        for(int i=lastIndex ; i >=0;i--){

            char c = ch[i];
            sb.append(c);
        }
        return sb.toString();
    }
}
