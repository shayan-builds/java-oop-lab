
import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Shayan");
        students.put(102, "Rahul");
        students.put(103, "Aman");
        students.put(104, "Meghana");

        System.out.println("Student Records:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        students.remove(103);

        System.out.println("After Removal: " + students);

        System.out.println("Student 101: " + students.get(101));

        System.out.println("Contains Key 102: " + students.containsKey(102));
    }
}
