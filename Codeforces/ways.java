//https://codeforces.com/problemset/problem/71/A

import java.util.*;
public class ways{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        while(a-->0){
            String s=sc.next();
            if(s.length()<=10){
                System.out.println(s);
            } else {
                System.out.println("" +s.charAt(0)+(s.length()-2)
                + s.charAt(s.length()-1));
            }
        }
    }
}
