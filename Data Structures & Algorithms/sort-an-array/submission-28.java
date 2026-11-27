class Solution{
    public int[] sortArray(int []arr){
        int start =0;
        int end = arr.length-1;

        quickSort(arr , start, end);

        return arr;
      
    }

    public void quickSort(int []arr , int start, int end){
    
    if(start >= end) return;
    
    int i =start;
    int j = end;
    int pivot = arr[(start+end)/2];

while(i<=j){
    while(arr[i]< pivot){
        i++;
    }
    while(arr[j] > pivot){
        j--;
    }

    if(i<=j){
        int temp = arr[i];
        arr[i]= arr[j];
        arr[j] = temp;
        i++;
        j--;
    }
    }

    quickSort(arr , start , j);
    quickSort(arr , i, end);
    
    }

}