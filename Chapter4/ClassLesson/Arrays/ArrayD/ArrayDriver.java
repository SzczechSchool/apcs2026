
/**
 * Write a description of class ArrayDriver here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayDriver
{
   public static void main(String[] args){
       // Create an array with initializer list
       int[] scores = {22,11,44,33,94,75,96};
       // Use default values
       int[] emptySlots = new int[5];
       
       //ArrayToolbox.printArray(scores);
       //ArrayToolbox.printArray(emptySlots);
       
        
       //System.out.println(scores[scores.length - 1]);
       
       //testing the curve method
       
       //ArrayToolbox.curveScores(scores, 5);
       //ArrayToolbox.selectionSort(scores);
       ArrayToolbox.insertionSort(scores);
       ArrayToolbox.printArray(scores);
   }
}
