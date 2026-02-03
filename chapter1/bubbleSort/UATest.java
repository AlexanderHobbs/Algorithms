package chapter1.bubbleSort;

public class UATest {
    public static void main(String[] args) {
        
    }

    public static void bubbleSort(int [] array){
        if(array == null || array.length < 2){
            return;
        }
        
        boolean swapped = false;

        for(int i = 0; i < array.length; i++){
            for(int j = 0; j < array.length-1; j++){
                if(array[j] > array[j+1]){
                    int value = array[j];
                    array[j] = array[j+1];
                    array[j+1] = value;
                    swapped = true;
                }
            }
            if(!swapped) break;
        }
    }
}
