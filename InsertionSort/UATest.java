public class UATest {
    public static void main(String[] args) {
        int [] array = {10,4,3,8,6,2,9,1,11,5};
        insertionSort(array);
        for(int i : array){
            System.out.println(i);
        }
    }


    public static void insertionSort(int [] array){
        for(int j = 1; j < array.length; j++){
            int i = j-1;
            int key = array[j];
            while(i >= 0 && array[i] > key){
                array[i+1] = array[i];
                i--;
            }
            array[i+1] = key;
        }
    }
}
