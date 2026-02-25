// GenericCollectionUtils.java
import java.util.*;

public class GenericCollectionUtils {

    // Method 1: Swap two elements in any List
    public static <T> void swap(List<T> list, int index1, int index2) {
        T temp = list.get(index1);
        list.set(index1, list.get(index2));
        list.set(index2, temp);
    }

    // Method 2: Find maximum element in a list (bounded generic)
    public static <T extends Comparable<T>> T findMax(List<T> list) {
        if (list == null || list.isEmpty()) return null;
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }

    // Method 3: Count how many times target appears in list
    public static <T> int countMatches(List<T> list, T target) {
        int count = 0;
        for (T item : list) {
            if (item.equals(target)) count++;
        }
        return count;
    }

    // Method 4: Reverse a list in-place
    public static <T> void reverse(List<T> list) {
        int left = 0, right = list.size() - 1;
        while (left < right) {
            swap(list, left, right);
            left++;
            right--;
        }
    }

    // Test methods
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>(Arrays.asList("apple", "banana", "cherry"));
        swap(words, 0, 2);
        System.out.println(words);  // [cherry, banana, apple]

        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9));
        System.out.println("Max: " + findMax(numbers));  // 9

        ArrayList<String> fruits = new ArrayList<>(Arrays.asList("apple", "banana", "apple", "cherry"));
        System.out.println("Apple count: " + countMatches(fruits, "apple"));  // 2

        reverse(words);
        System.out.println("Reversed words: " + words);  // [apple, banana, cherry]
    }
}