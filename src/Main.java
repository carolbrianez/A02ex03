public class Main{
    public static void main(String[] args) {

    User a = new User(1, "Ana Carolina", "ADS");
    User b = new User(2, "Lorena", "Arquitetura");
    User c = new User();
    User d = new User();

        System.out.println(a.getId());
        System.out.println(a.getNome());
        System.out.println(a.getCurso());

        System.out.println(b.getId());
        System.out.println(b.getNome());
        System.out.println(b.getCurso());

        System.out.println(c.getId());

        System.out.println(d.getId());
    }
}