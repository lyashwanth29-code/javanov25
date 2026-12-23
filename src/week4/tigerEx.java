package week4;
class lion{
    void eat(){
        System.out.println("simple eating");
    }
    void eat(String chicken){
        System.out.println("chicken");
    }
    void eat(int bisleri){
        System.out.println("bisleri");
    }
}
public class tigerEx {
    public static void main(String[] args) {
        lion obj=new lion();
        obj.eat();
        obj.eat("sugana chicken");
        obj.eat("water");
    }
}