package chapter1.mergeSort;

public class UATest2 {
    public static void main(String[] args) {
        int [] array = {10,8,4,23,12,7,3,22,25,29,30,34};
        mergeSort(array, 0, array.length-1);

        for(int i : array){
            System.out.println(i);
        }
    }

    public static void mergeSort(int [] array, int left, int right){
        if(array == null || left >= right){
            return;
        }

        int mid = (left + right) / 2;

        mergeSort(array, left, mid);
        mergeSort(array, mid+1, right);
        merge(array,left,mid,right);
    }

    public static void merge(int [] array, int left, int mid, int right){
        int leftNum = mid - left + 1;
        int rightNum = right - mid;

        int [] leftArr = new int[leftNum];
        int [] rightArr = new int [rightNum];

        for(int i = 0; i < leftNum; i++){
            leftArr[i] = array[left+i];
        }

        for(int j = 0; j < rightNum; j++){
            rightArr[j] = array[mid+1+j];
        }

        int i = 0, j = 0, k = left;

        while(i < leftNum && j < rightNum){
            if(leftArr[i] <= rightArr[j]){
                array[k++] = leftArr[i++];
            }else{
                array[k++] = rightArr[j++];
            }

        }

        while(i < leftNum){
            array[k++] = leftArr[i++];
        }

        while(j < rightNum){
            array[k++] = rightArr[j++];
        }
    }
}
