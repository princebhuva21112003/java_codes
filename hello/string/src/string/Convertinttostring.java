//we can convert int into string to three method

package string;
import java.io.*;
import java.util.Scanner;

public class Convertinttostring {

    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int n = p.nextInt();
        String s = String.valueOf(n);
       
        System.out.println(s);
        
    }
}
