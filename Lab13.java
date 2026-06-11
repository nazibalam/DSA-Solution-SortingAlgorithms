import java.util.Arrays;
public class Lab13{
    static void selectionSort(int arr[]){
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            int min_index=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[i]) min_index = j;
            }
            if(i!=min_index){
                int temp = arr[min_index];
                arr[min_index] = arr[i];
                arr[i] = temp;
            }
        }
    }

    public static void main(String[] args) { 
 
  int arr[] = { 10, 5, 30, 25, 15, 20 }; 
 
  System.out.println(Arrays.toString(arr)); 
  selectionSort(arr); 
  System.out.println(Arrays.toString(arr)); 
 } 
} 
