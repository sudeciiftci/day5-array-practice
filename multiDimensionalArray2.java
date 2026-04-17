public class multiDimensionalArray2 {
    public static void main(String[] args) {

        int[][] arr = {
            {2, 4, 6},
            {1, 3, 5},
            {7, 8, 9}
        };

        for(int i = 0; i < arr.length; i++){
            int sum = 0;

            for(int j = 0; j < arr[i].length; j++){
                sum += arr[i][j];
            }

            System.out.println((i + 1) + ". row sum: " + sum);
        }
    }
}