import java.util.ArrayList;
import java.util.Scanner;

public class PowerSetGenerator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter elements of the set:");
        String line = input.nextLine();

        String[] elements = line.split("\\s+");

        ArrayList<ArrayList<String>> powerSet = generatePowerSet(elements);

        System.out.println("\nPower Set:");
        for (ArrayList<String> subset : powerSet) {
            System.out.println(subset);
        }

        input.close();
    }

    public static ArrayList<ArrayList<String>> generatePowerSet(String[] elements) {
        ArrayList<ArrayList<String>> powerSet = new ArrayList<>();

        int totalSubsets = (int) Math.pow(2, elements.length);

        for (int i = 0; i < totalSubsets; i++) {
            ArrayList<String> subset = new ArrayList<>();

            for (int j = 0; j < elements.length; j++) {
                if ((i & (1 << j)) != 0) {
                    subset.add(elements[j]);
                }
            }

            powerSet.add(subset);
        }

        return powerSet;
    }
}