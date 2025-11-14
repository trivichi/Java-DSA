package sortingAlgorithms;

public class mergeSort {
    public static void conquer(int arr[], int left, int mid, int right){
        int[] merged=new int[right-left+1];
        int ind1=left;
        int ind2=mid+1;
        int x=0;

        while(ind1<=mid && ind2<=right){
            if(arr[ind1]<=arr[ind2]){
                merged[x++]=arr[ind1++];
            }
            else{
                merged[x++]=arr[ind2++];
            }
        }

        while(ind1<=mid){
            merged[x++]=arr[ind1++];
        }
        while(ind2<=right){
            merged[x++]=arr[ind2++];
        }

        for(int i=0,j=left;i<merged.length;i++,j++){
            arr[j]=merged[i];
        }
    }

    public static void divide(int arr[], int left, int right){
        if(left>=right) return;
        int mid=left+(right-left)/2;
        divide(arr, left, mid);
        divide(arr, mid+1, right);
        conquer(arr, left, mid, right);
    }
}
