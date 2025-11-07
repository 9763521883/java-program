
class Perso {

    private int id;
    private String name;

    void setName(String pname) {
        name = pname;
    }
    String getName(){
        return name;
    }

    public class Person {

        public static void main(String[] args) {
            Perso p = new Perso();
            p.setName("Akash");
            System.out.println(p.getName());
        }
    }
}
