package A_arrays_and_loops;

public class StudentSubmission {
    /**
     * A method that should reverse any array of integers it is given
     * 
     * @param input - an array of integers to revers
     * @return the reversed array of integers
     */
    public static int[] reverseArray(int[] input) {
        int[] result = new int[input.length];
        for(int i = 0; i < input.length; i++){
            result[i] = input[input.length - 1 - i];
        } 
        return result;
    }

    /**
     * A method that should return the sum of all the elements in an array of
     * integers
     * 
     * @param input - an array of integers to sum
     * @return the sum of all the elements in the array
     */
    public static int sumArray(int[] input) {
        int sum = 0;
        for(int num : input){
            sum += num;
        }
        return sum;
    }

    /**
     * A method that should return the average of all the elements in an array of
     * integers
     * 
     * @param input - an array of integers to average
     * @return the average of all the elements in the array
     */
    public static double averageArray(int[] input) {
        double sum = 0;
        for(int i = 0; i < input.length; i++){
            sum += input[i];
        }

        return (double) sum / input.length;
    }

    /**
     * A method that should return the maximum value in an array of integers
     * 
     * @param input - an array of integers to find the maximum value
     * @return the maximum value in the array
     */
    public static int maxArray(int[] input) {
        int max = input[0];
        for(int i = 1; i < input.length; i++){
            max = Math.max(max, input[i]);
        }
        return max;
    }
}