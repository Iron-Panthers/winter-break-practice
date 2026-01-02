package A_arrays_and_loops;

public class StudentSubmission {
    /**
     * A method that should reverse any array of integers it is given
     * 
     * @param input - an array of integers to revers
     * @return the reversed array of integers
     */
    public static int[] reverseArray(int[] input) {
        int[] reversedArray = new int[input.length];
        for (int i = 0; i < input.length; i ++){
            reversedArray[i] = input[input.length - (i + 1)];
        }
        return reversedArray;
    }

    /**
     * A method that should return the sum of all the elements in an array of
     * integers
     * 
     * @param input - an array of integers to sum
     * @return the sum of all the elements in the array
     */
    public static int sumArray(int[] input) {
        int runningSum = 0;
        for (int i = 0; i < input.length; i ++){
            runningSum += input[i];
        }
        return runningSum;
    }

    /**
     * A method that should return the average of all the elements in an array of
     * integers
     * 
     * @param input - an array of integers to average
     * @return the average of all the elements in the array
     */
    public static double averageArray(int[] input) {
        int sum = sumArray(input);
        return (double) sum / input.length;
    }

    /**
     * A method that should return the maximum value in an array of integers
     * 
     * @param input - an array of integers to find the maximum value
     * @return the maximum value in the array
     */
    public static int maxArray(int[] input) {
        int maxValue = input[0];
        for (int i = 0; i < input.length; i ++){
            if (input[i] > maxValue){
                maxValue = input[i];
            }
        }
        return maxValue;
    }
}