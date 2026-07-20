//benifit of p.hasNext()== true

//Sample Input
//
//Hello world
//I am a file
//Read me until end-of-file.
//Sample Output
//
//1 Hello world
//2 I am a file
//3 Read me until end-of-file.


package string;

import java.io.*;
import java.util.Scanner;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        for(int i=1;p.hasNext()== true;i++){    
        String s = p.nextLine();
        System.out.println(i + " " +s);
       
        }
    }
}

