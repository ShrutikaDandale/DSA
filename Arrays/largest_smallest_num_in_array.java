package Arrays;
import java.util.*;

public class largest_smallest_num_in_array {

    public static int getLargest(int numbers[]) {

        // min max are the predefine classes used for min and max values
        
        int largest = Integer.MIN_VALUE; //-minus infinity
        int smallest = Integer.MAX_VALUE; //plus infinity
        
        for(int i=0; i<numbers.length; i++){
            if(largest < numbers[i]){
                largest = numbers[i];
            }
            if(smallest > numbers[i]){
                smallest = numbers[i];
                System.out.println("smallest value is " + smallest);
            }
            
        }
        return largest;
        
    }
    public static void main(String[] args) {
        int numbers [] = {1, 3, 6, 7};
        System.out.println("largest value is " + getLargest(numbers) );
    }
}
