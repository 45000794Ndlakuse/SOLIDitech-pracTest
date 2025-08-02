import java.util.List;
import java.util.Arrays;

public class Main
{
    public static List<Integer> findNumbersWithCount(int[] listOfNumbers, int countOfOccurrenceThreshold)
    {
        // Throw error only on truly invalid input
        if (listOfNumbers == null || countOfOccurrenceThreshold < 1) {
            throw new UnsupportedOperationException("Invalid input: null array or count threshold < 1.");
        }

        // If the array is empty, return an empty list
        if (listOfNumbers.length == 0) {
            return Arrays.asList(); // returns empty list
        }

        // Temporary array for results
        Integer[] tempResult = new Integer[listOfNumbers.length];
        int resultIndex = 0;

        for (int i = 0; i < listOfNumbers.length; i++) {
            int current = listOfNumbers[i];

            // Check if this number has already been checked
            boolean alreadyProcessed = false;
            for (int k = 0; k < i; k++) {
                if (listOfNumbers[k] == current) {
                    alreadyProcessed = true;
                    break;
                }
            }
            if (alreadyProcessed) continue;

            // Count occurrences
            int count = 0;
            for (int j = 0; j < listOfNumbers.length; j++) {
                if (listOfNumbers[j] == current) {
                    count++;
                }
            }

            if (count >= countOfOccurrenceThreshold) {
                tempResult[resultIndex++] = current;
            }
        }

        // Copy result to final array
        Integer[] finalResult = new Integer[resultIndex];
        for (int i = 0; i < resultIndex; i++) {
            finalResult[i] = tempResult[i];
        }

        return Arrays.asList(finalResult);
    }

    public static void main(String[] args)
    {
        List<Integer> result = findNumbersWithCount(new int[] {}, 2);
        System.out.println(result);  // Output: []
    }
}

