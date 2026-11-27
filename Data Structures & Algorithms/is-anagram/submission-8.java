class Solution {
    public static boolean isAnagram(String s, String t) {
        
        while(true){
            if(s.length()!=t.length())return false;
            if(s.length()==0 && t.length()==0) return true;

            char ch =s.charAt(0);

            s=s.replace(ch+"","");
            t=t.replace(ch+"","");
        }
    }

    public static void main(String[]args){
        String s ="racecar";
        String t= "carrace";

        boolean result = isAnagram(s,t);
        System.out.println(result);
    }
}
