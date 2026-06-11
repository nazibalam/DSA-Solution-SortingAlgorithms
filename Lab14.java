import java.sql.JDBCType;
import java.util.Arrays;

public class Lab14 {
    static void insertionSort(int arr[]){
        int n = arr.length;
        for(int i = 1;i<n;i++){
            int key = arr[i];
            int j = i-1;
            while(j>=0&& arr[j]>key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }
    public static void main(String[] args) { 
 
  int arr[] = { 10, 5, 30, 25, 15, 20 }; 
 
  System.out.println(Arrays.toString(arr)); 
  insertionSort(arr); 
  System.out.println(Arrays.toString(arr)); 
 } 
}
