public class CustomComparable implements Comparable<CustomComparable> {
    private int value;
    private String data;

    public CustomComparable(int value, String data) {
        this.value = value;
        this.data = data;
    }

    @Override
    public int compareTo(CustomComparable other) {
        if (this.value != other.value) {
            return Integer.compare(this.value, other.value);
        }
        return this.data.compareTo(other.data);
    }

    @Override
    public String toString() {
        return "CustomComparable{value=" + value + ", data='" + data + "'}";
    }

    public static void main(String[] args) {
        CustomComparable[] items = {
                new CustomComparable(5, "abc"),
                new CustomComparable(2, "xyz"),
                new CustomComparable(5, "aaa"),
                new CustomComparable(1, "test"),
                new CustomComparable(3, "demo")
        };

        System.out.println("До сортировки:");
        for (CustomComparable item : items) {
            System.out.println(item);
        }

        java.util.Arrays.sort(items);

        System.out.println("\nПосле сортировки:");
        for (CustomComparable item : items) {
            System.out.println(item);
        }
    }
}