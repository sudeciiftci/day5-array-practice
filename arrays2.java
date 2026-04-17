public class arrays2 {
    public static void main(String[] args) {

        int[] arr = {4, 7, 2, 9, 6, 3};

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                secondMax = max;
                max = arr[i];
            } 
            else if(arr[i] > secondMax && arr[i] != max){
                secondMax = arr[i];
            }
        }

        System.out.println("Maximum value: " + max);
        System.out.println("Second maximum value: " + secondMax);
    }
}