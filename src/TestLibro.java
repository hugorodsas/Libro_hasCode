public class TestLibro {
    static void main() {
        //Creamos los libros y usamos el equals
        Libro libro1 = new Libro("Alvaro","libro1",1990);

        Libro libro2 = new Libro("Alvaro","libro1",1990);

        System.out.println(libro1==libro2);

        System.out.println(libro1.equals(libro2));

        System.out.println(libro1.equals(null));

        System.out.println(libro1.equals("Quijote"));

        System.out.println(libro1.equals(libro1));
    }
}
