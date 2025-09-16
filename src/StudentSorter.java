class Student {
    String name;
    int chineseScore;
    int mathScore;

    public Student(String name, int chineseScore, int mathScore) {
        this.name = name;
        this.chineseScore = chineseScore;
        this.mathScore = mathScore;
    }

    public int getTotalScore() {
        return chineseScore + mathScore;
    }
}

public class StudentSorter {

    public static void quickSort(Student[] students, int low, int high) {
        if (low < high) {
            int pi = partition(students, low, high);
            quickSort(students, low, pi - 1);
            quickSort(students, pi + 1, high);
        }
    }

    private static int partition(Student[] students, int low, int high) {
        Student pivot = students[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (compare(students[j], pivot) > 0) {
                i++;
                swap(students, i, j);
            }
        }
        swap(students, i + 1, high);
        return i + 1;
    }

    private static int compare(Student s1, Student s2) {
        int totalScore1 = s1.getTotalScore();
        int totalScore2 = s2.getTotalScore();

        // Compare total scores
        if (totalScore1 != totalScore2) {
            return totalScore1>totalScore2?-1:0;
        }

        // Compare math scores
        if (s1.mathScore != s2.mathScore) {
            return s1.mathScore>s2.mathScore?-1:0;
        }

        // Compare names (pinyin)
        return s1.name.codePointAt(0)>s2.name.codePointAt(0)?-1:0;
    }

    private static void swap(Student[] students, int i, int j) {
        Student temp = students[i];
        students[i] = students[j];
        students[j] = temp;
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student("Li", 85, 90),
            new Student("Zhang", 90, 85),
            new Student("Wang", 85, 85),
            new Student("Liu", 90, 90)
        };

        quickSort(students, 0, students.length - 1);

        for (Student student : students) {
            System.out.println(student.name + ": " + student.getTotalScore());
        }
    }
}