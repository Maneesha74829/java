import java.util.*;
class demo
{
    static int spaceCount(String s){
        int count =0;
        for(int i=0;i<s.length();i++){
            if (s.charAt(i)==' '){
                count++;
            }
        }
        return count;
    }
public static void main(String[] args) {
    String s ="How are you";
    System.out.println(spaceCount(s));
     }
}