package WEEK5;
class saidad{
    void laddu(){
        System.out.println("saidad won");
    }
}
class sai extends saidad{
    void laddu(){
        System.out.println("sai won");
    }
    void bottle(){
        System.out.println("bottle");
    }
}
public class RuntimePolymorphismEx {
    public static void main(String[] args) {
        //sai obj=new sai();
        //saidad obj1=new saidad();
        saidad obj=new sai();
        obj.laddu();
        sai obj1=new sai();
        obj1.bottle();

    }
}
/*
saidad obj=new sai();
reference       actual object
 */