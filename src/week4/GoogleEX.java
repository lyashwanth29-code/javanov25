package week4;

class GoogleAccount {
    int id;// 101
    String pwd;// 1234

    public int getId() {
        return id;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }
}

public class GoogleEX {
    public static void main(String[] args){
        GoogleAccount obj=new GoogleAccount( 101, "rebel");
    }
}
