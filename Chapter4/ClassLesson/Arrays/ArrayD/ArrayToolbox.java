
/**
 * Write a description of class ArrayTest here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayToolbox
{
  // Helper Method to display array contents
  public static void printArray(int[] ar){
      System.out.print("[");
      for( int i = 0; i < ar.length; i++){
          System.out.print(ar[i]);
          if ( i < ar.length -1){
          System.out.print(", ");
      }}
      System.out.print("]");
  }
  // add bonus to any element of grades capping scores at 100
  public static void curveScores(int[] grades, int bonus)
  {
      for (int i =0; i < grades.length; i++){
          if (grades[i] + bonus > 100){
              grades[i] = 100;
          }
          else{
              grades[i] += bonus;
          }
      }
      printArray(grades);
      
  }
  // worse case O(n) time - linear time
  public static int linearSearch(int[] arr, int target){
      for (int i = 0; i < arr.length; i++){
      if (arr[i] == target){
      return i;
  }
}
  return -1;
}
public static int binarySearch(int[] arr, int target){
    int low = 0;
    int high = arr.length -1;
    while ( low <= high) {
        int middle = (low + high) / 2;
        if ( arr[middle] == target)
            return middle;
        
        else if( target < arr[middle])
            high = middle -1;
        
        else
            low = middle + 1;
        
    }
    
    return -1;
}
// Selection sort runs in 0(n^2)
// at most it performs are n-1 swaps
public static void selectionSort(int[] arr){
    
    for (int i = 0; i < arr.length - 1; i++){
        int min = arr[i];
        
        for ( int w = i + 1; w < arr.length; w++){
            if ( arr[w] < min){
                
                min = arr[w];
                arr[w] = arr[i];
            }
        }
        
        arr[i] = min;
    }
}
// Best case: 0(n) - linear time
// worst case : Quadratic time 0(n^2)
public static void insertionSort(int[] arr){
    for (int i = 1; i < arr.length; i++){
        int key = arr[i];
        int j = i -1;
        while( j>= 0 && arr[j] > key){
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j+1] = key;
        }
    }
}

