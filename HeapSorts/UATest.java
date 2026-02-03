package HeapSorts;

public class UATest {
  public static void main(String[] args) {
    int [] array = {8, 7 , 9 , 10, 22, 33, 4, 1};

    buildHeap(array);

    for(int i : array){
        System.out.println(i);
    }
    
  }

  public static void buildHeap(int [] array){

    int i = array.length / 2 - 1;

    while(i >= 0){
        heapifyDown(array,i);
        i--;
    }

  }

  public static void heapifyDown(int [] array, int i){

    int left = 2 * i;
    int right = 2 * i + 1;
    int largest = i;

    if(left < array.length && array[largest] < array[left]){
        largest = left;
    }

    if(right < array.length && array[largest] < array[right]){
        largest = right;
    }

    if(largest != i){
        swap(array, i, largest);
        heapifyDown(array, largest);
    }

}

  public static void swap(int [] array, int i, int largest){
    int temp = array[i];
    array[i] = array[largest];
    array[largest] = temp;
  }

}
