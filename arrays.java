public class arrays {
    public static void main(String[] args) {

        int[] arr = {4, 7, 2, 9, 6, 3};

        int max = arr[0];
        int min = arr[0];
        int evenCount = 0;
        int oddSum = 0;

        for(int i = 0; i < arr.length; i++){

            if(arr[i] > max){
                max = arr[i];
            }

            if(arr[i] < min){
                min = arr[i];
            }

            if(arr[i] % 2 == 0){
                evenCount++;
            } else {
                oddSum += arr[i];
            }
        }

        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
        System.out.println("Sum of odd numbers: " + oddSum);
        System.out.println("Number of even numbers: " + evenCount);
    }
}