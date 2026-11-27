class Solution{
    public static int[] sortArray(int []arr){
        quickSort(arr,0,arr.length-1);
        return arr;

    }

    public static void quickSort(int[]arr , int st, int end){
        if(st>=end) return ;

         int i= st;
         int j= end;
         int pivot = (st+end)/2;

         while(arr[i] < arr[pivot]) i++;
         while(arr[j] > arr[pivot])j--;

         if(i <=j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
         }
         quickSort(arr, st ,j);
         quickSort(arr, i ,end);
    }


    public static void main(String[]args){
        int[] arr = {1,2,5,4,7,8,4,5,2,2};

        sortArray(arr);
        System.out.println(Arrays.toString(arr));
    }
}