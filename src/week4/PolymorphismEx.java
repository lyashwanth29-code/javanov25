package week4;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));

    }
}
/*
Polymorphism - 2 types

Compile Time polymorphism (method overloading)
Runtime Polymorphism (method overriding)

Compile Time polymorphism (method overloading)
------------------------------------------------
Same class
Method name should same
Method type should same
Number of parameters should be different
------------------------------------------------
Runtime Polymorphism (method overriding)
------------------------------------------------
Multiple classes
Method name should same
Method type should same
Number of parameters should be Same

----------------------------------------------
 */