
import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Shayan");
        names.add("Rahul");
        names.add("Aman");
        names.add("Meghana");

        System.out.println("ArrayList: " + names);

        names.remove("Aman");

        System.out.println("After Removal: " + names);

        Collections.sort(names);

        System.out.println("After Sorting: " + names);

        System.out.println("Element at index 1: " + names.get(1));

        System.out.println("Size: " + names.size());
    }
}
