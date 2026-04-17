public class multiDimensionalArray {
    public static void main(String[] args) {

        int[][] array = {
            {2, 4, 6},
            {1, 3, 5},
            {7, 8, 9}
        };

        int sum = 0;

        for(int i = 0; i < array.length; i++){
            for(int j = 0; j < array[i].length; j++){
                if(i == j){
                    sum += array[i][j];
                }
            }
        }

        /*
        // Alternative
        for(int i = 0; i < array.length; i++){
            sum += array[i][i];
        }
        */

        System.out.println("Diagonal sum: " + sum);
    }
}