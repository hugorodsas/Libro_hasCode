public class TestLibro {
    static void main() {
        Libro libro1 = new Libro("Alvaro","libro1",1992);

        Libro libro2 = new Libro("Alvaro","libro1",1992);

        System.out.println(libro1==libro2);

        System.out.println(libro1.equals(libro2));

        System.out.println(libro1.equals(null));

        System.out.println(libro1.equals("Quijote"));

        System.out.println(libro1.equals(libro1));
    }
}
