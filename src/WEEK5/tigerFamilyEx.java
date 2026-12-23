package WEEK5;
class sherni{
    void eatingGame(){
        System.out.println("sherni won");
    }
}
class puliBidda extends sherni{
    void eatingGame(){
        System.out.println("puliBidda won");
    }

}
class pulichinniBidda extends puliBidda{
    void eatingGame(){
        System.out.println("pulichinniBidda won");
    }
    void ludoGame(){
        System.out.println("pulichinniBidda ludo won");
    }
}
public class tigerFamilyEx {
    public static void main(String[] args) {
        sherni obj=new pulichinniBidda();
        pulichinniBidda obj1=new pulichinniBidda();
        obj.eatingGame();
        obj1.ludoGame();


    }
}
