package FILEHANDLING;
import java.util.*;

public class Task04 {
    public static <T extends Number & Comparable<T>> void sortList(List<T> list) {
        Collections.sort(list);
    }
    public static double sumList(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }
    public static <T extends Number & Comparable<T>> T maxValue(List<T> list) {
        return Collections.max(list);
    }
    public static void main(String[] args) {
        List<Number> list = new ArrayList<>();
        list.add(10);
        list.add(5.5);
        list.add(20);
        list.add(3.2);
        List<Double> newList = new ArrayList<>();
        for (Number n : list) {
            newList.add(n.doubleValue());
        }
        sortList(newList);
        double sum = sumList(newList);
        double max = maxValue(newList);
        System.out.println("Sorted List: " + newList);
        System.out.println("Sum: " + sum);
        System.out.println("Max: " + max);
    }
}