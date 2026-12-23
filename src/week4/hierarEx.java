package week4;
class Mom{
    int  height(){
        return 6;
    }
}
class Sister extends Mom{
    int height(){
        return 7;
    }
}
class Brother extends Mom{
    void exam(){
        System.out.println(" skip exam");
    }

}
public class hierarEx {
    public static void main(String[] args) {
        Mom obj=new Mom();
        System.out.println(obj.height());
        Sister obj2=new Sister();
        System.out.println(obj2.height());
        Brother obj1=new Brother();
        obj1.exam();

    }
}