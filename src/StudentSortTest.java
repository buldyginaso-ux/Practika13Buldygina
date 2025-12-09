public class StudentSortTest {

    public static void insertionSort(Comparable<Student>[] array) {
        for (int i = 1; i < array.length; i++) {
            Comparable<Student> current = array[i];
            int j = i - 1;

            while (j >= 0 && array[j].compareTo((Student)current) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student(5, "Иван", 4.2),
                new Student(2, "Мария", 4.8),
                new Student(8, "Петр", 3.9),
                new Student(1, "Анна", 4.5),
                new Student(4, "Сергей", 3.7)
        };

        System.out.println("До сортировки:");
        for (Student s : students) {
            System.out.println(s);
        }

        insertionSort(students);

        System.out.println("\nПосле сортировки вставками по ID:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
