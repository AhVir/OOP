class student {
    String name;
    int age;

    void study(){
        System.out.println(name + " is studying.");
    }

    student returnObject(){
        return this;
    }
}


public class class_object {
    public static void main(String[] args) {
        student s1 = new student();
        s1.name = "Alice";
        s1.age = 20;
        s1.study();

        student s2 = new student();
        s2.name = "Bob";
        s2.age = 22;
        s2.study();


        student s3 = s1.returnObject();
        System.out.println("s3 name: " + s3.name);
        s3.name = "Tanvir";

        System.out.println("s1 name: " + s1.name);
        System.out.println("s3 name: " + s3.name);
    }
}