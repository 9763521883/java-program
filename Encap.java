
class en {

    private int a = 10;
    private int b = 40;

    void setInt(int a) {
        this.a = a;

    }

    int getInt() {
        return a;
    }
}

public class Encap {

    public static void main(String[] args) {
        en e = new en();
        e.setInt(20);
        System.out.println(e.getInt());
    }

}
