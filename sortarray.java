import java.util.Arrays;

public class sortarray {
    public static void main(String[] args) {
        String[] names = {"Amna", "Ali", "Aqsa", "Sana", "Kinza"};

        // Sorting the array
        Arrays.sort(names);

        // Print sorted array
        System.out.println("Sorted Names:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}
