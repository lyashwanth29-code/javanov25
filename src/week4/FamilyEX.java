package week4;

class Ammamma{
    void chubby(){
        System.out.println("so cute");
    }
}
class Amma extends Ammamma{

}

class son extends Amma{

}
public class FamilyEX {
    public static void main() {
        son obj = new son();
        obj.chubby();

    }
}