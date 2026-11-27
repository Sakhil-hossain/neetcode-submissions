class Solution {

    public  int[] sortColors(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
        return arr;
    }

    public  void quickSort(int[] arr, int st, int end) {

        if (st >= end) return;

        int i = st;
        int j = end;

        int pivot =arr[(st+end)/2];

     
        while(i<=j){
            while (arr[i] < pivot) i++;

            while (arr[j] > pivot) j--;

            if (i <= j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j--;
            }
            }
        

        quickSort(arr, st, j);
        quickSort(arr, i, end);
    }


}