class Student {
    int rollNo;
    String name;
    int marks;
}

public class JaggedArray {
    static void main(String[] args) {
        int nums[][] = new int[3][];

        int nums2[][][] = new int[4][][]; // 3 Dimensional array

        nums[0] = new int[3];
        nums[1] = new int[4];
        nums[2] = new int[2];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                nums[i][j] = (int) (Math.random() * 10);
            }
        }

        for (int m[] : nums) {
            for (int n : m) {
                System.out.print(n + " ");
            }
            System.out.println();
        }

        Student student1 = new Student();
        student1.rollNo = 1;
        student1.name = "Navin";
        student1.marks = 88;

        Student student2 = new Student();
        student2.rollNo = 2;
        student2.name = "Harsh";
        student2.marks = 67;

        Student student3 = new Student();
        student3.rollNo = 3;
        student3.name = "Kiran";
        student3.marks = 97;

        Student students[] = new Student[3];
        students[0] = student1;
        students[1] = student2;
        students[2] = student3;

//        for (int i = 0; i < students.length; i++) {
//            System.out.println(students[i].name + " : " + students[i].marks);
//        }

        for (Student student : students) {
            System.out.println(student.name + " : " + student.marks);
        }
    }
}
