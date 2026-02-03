package mergeSort;

public class UATest {
    public static void main(String[] args) {
        int [] array = {3,45,76,8,31,5,64,78,23,43,87,4};
        mergeSort(array, 0, array.length-1);
        for(int i : array){
            System.out.println(i);
        }
    }

    public static void mergeSort(int [] array, int left, int right){
        if(left  >= right){
            return;
        }

        int mid = (left + right) / 2;
        mergeSort(array, left, mid);
        mergeSort(array,mid+1,right);
        merge(array,left,mid,right);
    }   

    public static void merge(int [] array, int left, int mid, int right){
        int L = mid - left + 1;
        int R = right - mid;
        int [] leftArr = new int[L];
        int [] rightArr = new int[R];

        for(int i = 0; i < L; i++){
            leftArr[i] = array[left+i];
        }
        for(int j = 0; j < R; j++){
            rightArr[j] = array[mid+1+j];
        }

        int i = 0, j =0;
        int k = left;

        while(i < L && j < R){
            if(leftArr[i] < rightArr[j]){
                array[k++] = leftArr[i++];
            }else{
                array[k++] = rightArr[j++];
            }
        }

        while(i < L){
            array[k++] = leftArr[i++];
        }
        while(j < R){
            array[k++] = rightArr[j++];
        }

    }
}
