package week3;
public class overloadingEx {
    int id;
    String name;
    int age;
    overloadingEx(int id, String name) {
        this.id = id;
        this.name = name;

    }
    overloadingEx(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(id + " " + name + " " + age);
    }
    public static void main(String[] args) {
        overloadingEx obj = new overloadingEx(111, "Karan");

        overloadingEx obj2 = new overloadingEx(222, "Aryan", 25);
        obj.display();
        obj2.display();

    }

}