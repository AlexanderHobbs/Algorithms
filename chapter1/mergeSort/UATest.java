package chapter1.mergeSort;

public class UATest {
    public static void main(String[] args) {
        int [] array = {25,38,45,12,40,32,22,9,10};
        mergeSort(array);
        for(int i : array){
            System.out.println(i);
        }
    }

    public static void mergeSort(int [] array){
        if(array == null || array.length < 2){
            return;
        }
         mergeSort(array, 0, array.length-1);
    }

    public static void mergeSort(int [] array, int left, int right){
        if(left >= right){
            return;
        }

        int mid = left + (right - left)/2;

        mergeSort(array, left, mid);
        mergeSort(array, mid+1, right);
        merge(array, left, mid, right);
    }

    public static void merge(int[]array, int left, int mid, int right){
        int n1 = mid - left +1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for(int i =0; i < n1; i++){
            L[i] = array[left + i];
        }
        for(int j = 0; j < n2; j++){
            R[j] = array[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

        while(i < n1 && j < n2){
            if(L[i] <= R[j]){
                array[k++] = L[i++];
            }else{
                array[k++] = R[j++];
            }
        }

        while(i < n1){
            array[k++] = L[i++];
        }

        while(i < n2){
            array[k++] = L[i++];
        }


    }
}
