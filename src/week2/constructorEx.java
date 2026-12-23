package WEEK2;

class Baby {
    String name;

    Baby(String name) {
        this.name = name;
    }
}
public class constructorEx{
    public static void main(String[] args) {

        Baby obj = new Baby("any");

        System.out.println(obj.name);
    }
}
/*
constructor
it is a special type of method(but not a method)
no return type
it is used to initialize an object
it is called when object is created
 */