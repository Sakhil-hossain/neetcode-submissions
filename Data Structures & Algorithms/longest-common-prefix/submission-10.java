class Solution {
    public static String longestCommonPrefix(String[] strs) { 
        
        String first = strs[0];

        for(int i =0 ;i<first.length();i++){
            char currentCharacter = first.charAt(i);

            for(int j =1 ;j<strs.length; j++){
                if(i >= strs[j].length() || strs[j].charAt(i) != currentCharacter){
                    return first.substring(0 , i);
                }

            }
        }
        return first;
       
    }

    public static void main(String[]args){
         String[] strs ={"bat","bag","bank","band"};

         String res =longestCommonPrefix(strs);
         System.out.println(res);
    }
}