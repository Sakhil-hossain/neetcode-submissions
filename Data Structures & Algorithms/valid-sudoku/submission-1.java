class Solution {
    public boolean isValidSudoku(char[][] board) {

        Set<String > set = new HashSet<>();

        for(int  i=0 ;i<9;i++){
            for(int j =0 ;j<9 ;j++){
                
                char  num = board[i][j];

                if(num == '.') continue;

                String rowCheck = num + "in row " + i;
                String  colCheck = num + "in col" + j;
                String boxCheck = num + "in box" + i/3 +"-" +j/3;

                if(!set.add(rowCheck) ||
                   !set.add(colCheck) ||
                   !set.add(boxCheck)
                ){
                    return false;
                }
            

            }
        }
        return true;
        

        
    }
}
