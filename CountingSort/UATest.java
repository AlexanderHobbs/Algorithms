package CountingSort;

public class UATest {
    public static void main(String[] args) {
        int [] array = {1,5,4,3,9,1,4,8,5,3};
        int [] newArr = CountingSort(array);
        for(int i : newArr){
            System.out.println(i);
        }
    }

    public static int[] CountingSort(int[] array){
        int maxVal = array[0];
        for(int i = 1; i < array.length; i++){
            if(array[i] > maxVal){
                maxVal = array[i];
            }
        }
        int [] tempArray = new int [maxVal+1];
        for(int j = 0; j < array.length; j++){
            tempArray[array[j]]++;
        }
        for(int l = 1; l <= maxVal; l++){
            tempArray[l] = tempArray[l] + tempArray[l-1];
        }
        int [] returnArr = new int[array.length];
        for(int m = array.length-1; m >= 0; m--){
            returnArr[tempArray[array[m]]-1] = array[m];
            tempArray[array[m]]--;
        }

        return returnArr;
    }
}
