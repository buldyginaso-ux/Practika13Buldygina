import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return Double.compare(s2.getGpa(), s1.getGpa());
    }

    public static void quickSort(Student[] array, int low, int high) {
        if (low < high) {
            int pi = partition(array, low, high);
            quickSort(array, low, pi - 1);
            quickSort(array, pi + 1, high);
        }
    }

    private static int partition(Student[] array, int low, int high) {
        SortingStudentsByGPA comparator = new SortingStudentsByGPA();
        Student pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (comparator.compare(array[j], pivot) < 0) {
                i++;
                Student temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        Student temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student(1, "Анна", 4.5),
                new Student(2, "Мария", 4.8),
                new Student(3, "Иван", 4.2),
                new Student(4, "Сергей", 3.7),
                new Student(5, "Петр", 3.9)
        };

        System.out.println("До сортировки по GPA:");
        for (Student s : students) {
            System.out.println(s);
        }

        quickSort(students, 0, students.length - 1);

        System.out.println("\nПосле быстрой сортировки по GPA (убывание):");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}