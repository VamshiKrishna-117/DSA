
/*
Leetcode 1768: Merge Strings Alternately
problrm link: https://leetcode.com/problems/merge-strings-alternately/description/?envType=study-plan-v2&envId=leetcode-75
difficulty: Easy
*/

package Strings;

public class mergeStrings {
    
public String mergeAlternatively(String word1, String word2){

    StringBuilder merged = new StringBuilder();
    int i=0, j=0;


    while (i<word1.length()|| j<word2.length()){
        if(i<word1.length()){
            merged.append(word1.charAt(i));
            i++;
        }
        if(j<word2.length()){
            merged.append(word2.charAt(j));
            j++;
        }
    }
    return merged.toString();
}
public static void main (String[] args){
    String word1 = "abc";
    String word2 = "cdfgj";
    
    mergeStrings key = new mergeStrings();

    String result =key.mergeAlternatively(word1, word2);

    System.out.print("merged word :" + result);
}
}
