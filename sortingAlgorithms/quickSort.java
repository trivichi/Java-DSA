package sortingAlgorithms;

public class quickSort {
    public static int partition(int arr[], int low, int high){
        int pivot=arr[high];
        int i=low-1;

        for(int j=low; j<high;j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        i++;
        int temp=arr[i];
        arr[i]=pivot;
        arr[high]=temp;
        return i;
    }
    public static void sort(int arr[],int low, int high){
        if(low<high){
            int pind=partition(arr, low, high);
            sort(arr, low, pind-1);
            sort(arr, pind+1, high);
        }
    }
}
