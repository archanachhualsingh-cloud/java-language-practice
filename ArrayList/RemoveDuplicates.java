import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(List.of(2, 7, 9, 33, 50, 19, 72, 28, 32, 33, 9, 76, 93));

        Set<Integer> uniqueNumbers = new LinkedHashSet<>(list);
        list.clear();
        list.addAll(uniqueNumbers);

        System.out.println(list);
    }
}
