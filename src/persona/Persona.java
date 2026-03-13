package persona;

public class Persona {
    private int edad;

    public Persona(int edad) {
        this.edad = edad;
    }

    public boolean isMayorEdad() {
        if (this.edad < 0) {
            throw new IllegalArgumentException("Edad no válida");
        }
        return this.edad >= 18;
    }

    // AÑADE ESTO PARA PODER DARLE AL BOTÓN DE PLAY
    public static void main(String[] args) {
        Persona p1 = new Persona(20);
        System.out.println("¿Es mayor de edad (20 años)?: " + p1.isMayorEdad());

        Persona p2 = new Persona(15);
        System.out.println("¿Es mayor de edad (15 años)?: " + p2.isMayorEdad());
        
        // Prueba de error
        try {
            Persona p3 = new Persona(-5);
            p3.isMayorEdad();
        } catch (IllegalArgumentException e) {
            System.out.println("Test de error (-5 años): Funcionó, lanzó error.");
        }
    }
}