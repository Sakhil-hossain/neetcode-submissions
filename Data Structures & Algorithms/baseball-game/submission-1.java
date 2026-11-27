class Solution {
    public int calPoints(String[] operations) { 

        Stack <Integer> stack = new Stack<>();

        for(String ch : operations){

            if(ch.equals("C")){
                stack.pop();
            }
            else if(ch.equals("D")){
                int last = stack.peek();
                stack.push(last *2);
            }
            else if(ch.equals("+")){
                int last = stack.pop();
                int secondlast = stack.peek();

                stack.push(last);
                stack.push(last + secondlast);
            }
            else{
                stack.push(Integer.parseInt(ch));
            }

        }

        int sum =0 ;
        for(int num : stack){
            sum += num;
        }

        return sum;
    }
}