package sortingAlgorithms;
public class App {
    public static void main(String[] args) throws Exception {
        int arr[]={7,6,4,3,2,1};
        quickSort.sort(arr,0,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
