// 1. Segregamos la interfaz gorda en 3 interfaces específicas
interface Imprimible {
    void imprimir();
}

interface Escaneable {
    void escanear();
}

interface Faxeable {
    void enviarFax();
}

// 2. La Multifuncional implementa TODO (porque puede hacerlo todo)
class ImpresoraMultifuncional implements Imprimible, Escaneable, Faxeable {
    @Override
    public void imprimir() {
        System.out.println("Multifuncional: Imprimiendo...");
    }

    @Override
    public void escanear() {
        System.out.println("Multifuncional: Escaneando...");
    }

    @Override
    public void enviarFax() {
        System.out.println("Multifuncional: Faxeando...");
    }
}

// 3. La Básica SOLO implementa Imprimible (ISP en acción)
class ImpresoraBasica implements Imprimible {
    @Override
    public void imprimir() {
        System.out.println("Básica: Imprimiendo...");
    }
    // ¡Mira qué limpia! No hay métodos de escanear ni fax estorbando.
}

// 4. Ejecución
public class MainConISP {
    public static void main(String[] args) {
        // Instanciamos usando las interfaces específicas
        ImpresoraMultifuncional multi = new ImpresoraMultifuncional();
        ImpresoraBasica basica = new ImpresoraBasica();

        System.out.println("--- Escenario Correcto con ISP ---");

        // La multifuncional puede hacer todo
        multi.imprimir();
        multi.escanear();

        // La básica solo expone el método imprimir
        basica.imprimir();

        // El siguiente código ni siquiera compilaría (lo cual es perfecto):
        // basica.escanear(); // Error: El método escanear no existe en ImpresoraBasica

        System.out.println("\n¡Todo funcionó sin excepciones ni métodos vacíos!");
    }
}