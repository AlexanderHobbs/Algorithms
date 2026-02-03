package chapter1.insertionSort;

public class UATest {
    public static void main (String [] args){
        int [] array = {1,5,20,3,12,6,2,8};
        insertionSort(array);
        for(int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }
    }

    public static int [] insertionSort(int [] array){

        for(int j = 2; j < array.length; j++){
            int key = array[j];
            int i = j-1;
            while(i > 0 && array[i] > key){
                array[i+1] = array[i];
                i = i-1;
            }
            array[i+1] = key;
        }

        return array;
    }
}
