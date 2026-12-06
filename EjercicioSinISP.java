import java.util.ArrayList;
import java.util.List;

// 1. La Interfaz (Contrato)
interface Iproducto {
    public int ProductId();
    public String Titulo();
    public int AutorId(); // Aquí está el problema: no todos los productos tienen AutorId
    public int Precio();
}

// 2. Clase Libro (Implementa todo correctamente)
class Libro implements Iproducto {
    private int id;
    private String titulo;
    private int autorId;
    private int precio;

    // Constructor
    public Libro(int id, String titulo, int autorId, int precio) {
        this.id = id;
        this.titulo = titulo;
        this.autorId = autorId;
        this.precio = precio;
    }

    @Override
    public int ProductId() { return this.id; }

    @Override
    public String Titulo() { return this.titulo; }

    @Override
    public int AutorId() { return this.autorId; }

    @Override
    public int Precio() { return this.precio; }
}

// 3. Clase Pelicula (Tiene problemas con la interfaz actual)
class Pelicula implements Iproducto {
    private int id;
    private String titulo;
    private int precio;
    private int duracion;

    // Constructor
    public Pelicula(int id, String titulo, int precio, int duracion) {
        this.id = id;
        this.titulo = titulo;
        this.precio = precio;
        this.duracion = duracion;
    }

    @Override
    public int ProductId() { return this.id; }

    @Override
    public String Titulo() { return this.titulo; }

    @Override
    public int AutorId() {
        // VIOLACIÓN DE PRINCIPIOS SOLID (LSP e ISP)
        // La película no tiene Autor, pero la interfaz lo exige.
        throw new UnsupportedOperationException("Error: Una película no tiene AutorId, tiene Director.");
    }

    @Override
    public int Precio() { return this.precio; }

    // Método propio de Pelicula (no está en la interfaz)
    public int TiempodeDuracion() { return this.duracion; }
}

// 4. Clase Principal para ejecutar
public class EjercicioSinISP {
    public static void main(String[] args) {
        // Creamos una lista de productos
        List<Iproducto> inventario = new ArrayList<>();

        inventario.add(new Libro(1, "El Quijote", 101, 500));
        inventario.add(new Pelicula(2, "Matrix", 300, 136));

        System.out.println("--- Procesando Inventario ---");

        for (Iproducto prod : inventario) {
            System.out.println("Producto: " + prod.Titulo() + " | Precio: $" + prod.Precio());

            // Intentamos obtener el Autor (Aquí veremos el problema del diseño)
            try {
                System.out.println("Autor ID: " + prod.AutorId());
            } catch (UnsupportedOperationException e) {
                System.out.println(">> ALERTA: " + e.getMessage());
            }

            System.out.println("-----------------------------");
        }
    }
}