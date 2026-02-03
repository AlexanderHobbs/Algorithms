package minHeap;

public class UATest {
    public static void main(String[] args) {
        int [] array = {1,4,6,5,8,2,9,3};
        buildminheap(array);
        for(int i : array){
            System.out.print(i);
        }
    }

    public static void buildminheap(int [] array){
        int heapSize = array.length;
        for(int i = heapSize/2; i > 0; i--){
            heapifyDown(array, i);
        }
    }

    public static void heapifyDown(int [] array, int i){
        int smallest = i;
        int left = 2*i + 1;
        int right = 2*1+2;

        if(left < array.length && array[left] < array[smallest]){
            smallest = left;
        }
        if(right < array.length && array[right] < array[smallest]){
            smallest = right;
        }

        if(smallest != i){
            swap(array, smallest, i);
            heapifyDown(array, smallest);
        }
    }

    public static void swap(int [] array, int smallest, int i){
        int temp = array[i];
        array[i] = array[smallest];
        array[smallest] = temp;
    }
}
