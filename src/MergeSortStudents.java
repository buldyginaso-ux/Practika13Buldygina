public class MergeSortStudents {

    public static Student[] merge(Student[] list1, Student[] list2) {
        Student[] result = new Student[list1.length + list2.length];
        int i = 0, j = 0, k = 0;

        while (i < list1.length && j < list2.length) {
            if (list1[i].compareTo(list2[j]) < 0) {
                result[k++] = list1[i++];
            } else {
                result[k++] = list2[j++];
            }
        }

        while (i < list1.length) {
            result[k++] = list1[i++];
        }

        while (j < list2.length) {
            result[k++] = list2[j++];
        }

        return result;
    }

    public static void mergeSort(Student[] array) {
        if (array.length <= 1) {
            return;
        }

        int mid = array.length / 2;
        Student[] left = new Student[mid];
        Student[] right = new Student[array.length - mid];

        System.arraycopy(array, 0, left, 0, mid);
        System.arraycopy(array, mid, right, 0, array.length - mid);

        mergeSort(left);
        mergeSort(right);

        Student[] merged = merge(left, right);
        System.arraycopy(merged, 0, array, 0, array.length);
    }

    public static void main(String[] args) {
        Student[] group1 = {
                new Student(1, "Анна", 4.5),
                new Student(3, "Иван", 4.2),
                new Student(5, "Петр", 3.9)
        };

        Student[] group2 = {
                new Student(2, "Мария", 4.8),
                new Student(4, "Сергей", 3.7),
                new Student(6, "Ольга", 4.0)
        };

        System.out.println("Группа 1:");
        for (Student s : group1) {
            System.out.println(s);
        }

        System.out.println("\nГруппа 2:");
        for (Student s : group2) {
            System.out.println(s);
        }

        Student[] merged = merge(group1, group2);
        mergeSort(merged);

        System.out.println("\nОбъединенный отсортированный список:");
        for (Student s : merged) {
            System.out.println(s);
        }
    }
}