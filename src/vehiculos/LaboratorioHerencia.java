package vehiculos;

public class LaboratorioHerencia {
    public static void main(String[] args) {
        System.out.println("--- PRUEBA DE HERENCIA EN JAVA (LABORATORIO) ---");
        
        // 1. Instanciamos un Barco (Clase Nieta)
        Barco miBarco = new Barco();

        // Accediendo a atributos y métodos heredados (Abuelo: Vehiculo, Padre: Acuatico)
        miBarco.nombreVehiculo = "Titanic"; // Atributo de Vehiculo [cite: 86]
        miBarco.nombreAcuatico = "Buque";    // Atributo de Acuatico [cite: 83]

        System.out.println("\n--- Objeto: Barco ---");
        System.out.println("Nombre Heredado (Vehiculo): " + miBarco.nombreVehiculo);
        
        // El Barco usa el método de la clase Abuela
        System.out.println("Llama al método 'transportar()' (Vehiculo): " + miBarco.transportar()); // [cite: 87]
        
        // El Barco usa el método de la clase Padre
        System.out.println("Llama al método 'navegar()' (Acuatico): " + miBarco.navegar()); // [cite: 84]
        
        // El Barco usa su propio método
        System.out.println("Llama al método 'prenderMotor()' (Barco): " + miBarco.prenderMotor()); // [cite: 96]
        
        System.out.println("\n-------------------------------------------");
        
        // 2. Instanciamos un Avion (Clase Nieta)
        Avion miAvion = new Avion();
        miAvion.nombreVehiculo = "Concorde"; // Atributo heredado de Vehiculo
        
        System.out.println("\n--- Objeto: Avion ---");
        System.out.println("Nombre Heredado (Vehiculo): " + miAvion.nombreVehiculo);
        
        // El Avion usa el método de la clase Abuela
        System.out.println("Llama al método 'transportar()' (Vehiculo): " + miAvion.transportar()); 
        
        // El Avion usa el método de la clase Padre
        System.out.println("Llama al método 'volar()' (Aereo): " + miAvion.volar()); // [cite: 91]

        System.out.println("\n--- Demostración de Restricción de Herencia ---");
        // miAvion.navegar(); 
        // Esta línea, si no está comentada, generaría un error de compilación.
        // La guía lo explica así: no puede usar el método navegar() de la clase Acuatico, 
        // ya que no es de tipo Acuatico, a pesar de estar en el mismo árbol de herencia mayor[cite: 100].
        System.out.println("El Avion NO puede usar el método 'navegar()' de la clase Acuatico, ya que no es de tipo Acuatico. [cite: 100]");
        
        System.out.println("\n--- FIN DE PRUEBA DE LABORATORIO ---");
    }
}