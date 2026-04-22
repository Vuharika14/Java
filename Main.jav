public class Main {
    public static void main(String[] args) {

        // Hello World
        System.out.println("Hello");

        // Array Example
        int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for(int i : arr) {
            sum += i;
        }
        System.out.println("Sum of array: " + sum);

        // OOP Example
        Student s = new Student("Vuharika", 21);
        s.display();
    }
}

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
