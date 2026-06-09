import java.util.Arrays;

public class StudentGrouping {

    public static void main(String[] args) {
        int[] skills = {8, 1, 4, 9, 3, 7};
        groupStudents(skills);
    }

    public static void groupStudents(int[] skills) {
        // Sort the array
        Arrays.sort(skills);

        System.out.println("Groups:");
        int totalDifference = 0;

        // Pair adjacent elements
        for (int i = 0; i < skills.length; i += 2) {
            int diff = skills[i + 1] - skills[i];
            totalDifference += diff;
            System.out.println("(" + skills[i] + "," + skills[i + 1] + ") difference = " + diff);
        }

        System.out.println("\nTotal Difference = " + totalDifference);
    }
}
