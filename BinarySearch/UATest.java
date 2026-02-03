package BinarySearch;

public class UATest {
    public static void main(String[] args) {
        int [] array = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16};
        System.out.println(binarySearch(array, 10, 0, array.length));

    }

    public static int binarySearch(int [] array, int key, int low, int high){
        if(low > high){
            return -1;
        }
        int mid = (low + high) / 2;

        if(key == array[mid]){
            return mid;
        }else if(key < array[mid]){
            return binarySearch(array, key, low, mid -1);
        }else{
            return binarySearch(array, key, mid + 1, high);
        }
    }
}
