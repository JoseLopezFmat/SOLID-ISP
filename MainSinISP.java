// 1. La Interfaz "Gorda" (Tiene demasiadas responsabilidades)
interface MaquinaInteligente {
    void imprimir();
    void escanear();
    void enviarFax();
}

// 2. La Impresora Multifuncional (La "heroína" que hace todo)
class ImpresoraMultifuncional implements MaquinaInteligente {
    @Override
    public void imprimir() {
        System.out.println("Multifuncional: Imprimiendo documento...");
    }

    @Override
    public void escanear() {
        System.out.println("Multifuncional: Escaneando imagen...");
    }

    @Override
    public void enviarFax() {
        System.out.println("Multifuncional: Enviando fax...");
    }
}

// 3. La Impresora Básica (La "víctima" del mal diseño)
class ImpresoraBasica implements MaquinaInteligente {
    @Override
    public void imprimir() {
        System.out.println("Básica: Imprimiendo documento...");
    }

    @Override
    public void escanear() {
        // VIOLACIÓN: Obligada a implementar algo que no puede hacer.
        throw new UnsupportedOperationException("Error: Soy básica, no sé escanear.");
    }

    @Override
    public void enviarFax() {
        // VIOLACIÓN: Obligada a implementar algo que no puede hacer.
        throw new UnsupportedOperationException("Error: Soy básica, no tengo fax.");
    }
}

// 4. Ejecución
public class MainSinISP {
    public static void main(String[] args) {
        System.out.println("--- Probando Impresora Multifuncional ---");
        MaquinaInteligente multi = new ImpresoraMultifuncional();
        multi.imprimir();
        multi.escanear(); // Funciona

        System.out.println("\n--- Probando Impresora Básica ---");
        MaquinaInteligente basica = new ImpresoraBasica();
        basica.imprimir(); // Funciona

        try {
            System.out.println("Intentando escanear con la básica...");
            basica.escanear(); // ¡CRASH! Explota en tiempo de ejecución
        } catch (Exception e) {
            System.out.println("¡Excepción atrapada!: " + e.getMessage());
        }
    }
}