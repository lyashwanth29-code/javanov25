package week4;

class dad{
    int height(){
        return 6;
    }
}
class son1 extends dad{
    int height(){
        return 7;
    }

}
public class inheritanceEx {
    public static void main(String[] args) {
        dad obj=new son1();
        System.out.println(obj.height());

    }
}
/* inheritance
acquiring properties & methods from 1 class to another class
total 5
single
multiple
hybrid
multi level
hierarchial
java doesn't support multiple & hybrid
 */