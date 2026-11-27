class Solution {
    public static void reverseString(char[] str) {
       int i= 0;
       int j = str.length-1;

       while(i<=j){
        char temp = str[i];
        str[i]= str[j];
        str[j]=temp;
        i++;
        j--;
       }
        
    }

    public static void main(String[]args){
        char [] str ={'s','a','k','h','i','l'};

        reverseString(str);
        

    }
}