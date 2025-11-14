class Student {
    String name;
    int marks;

    void show() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("-----------------------");
    }
}

public class Studentdetailsoops {
    public static void main(String[] args) {

        Student[] s = new Student[10];

        String[] names = {"Sam", "Tom", "Aarav", "Mia", "Rahul",
                          "Sara", "Aditya", "Tina", "Karan", "Riya"};

        int[] marks = {98, 97, 96, 95, 94, 93, 92, 91, 90, 89};

        for (int i = 0; i < 10; i++) {
            s[i] = new Student();
            s[i].name = names[i];
            s[i].marks = marks[i];
        }

        for (int i = 0; i < 10; i++) {
            s[i].show();
        }
    }
}
