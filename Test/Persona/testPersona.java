package persona;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// He cambiado el nombre a testPersona para que coincida con tu archivo
public class testPersona {

    @Test
    public void test1_NoValida_MenosUno() {
        Persona p = new Persona(-1);
        assertThrows(IllegalArgumentException.class, () -> p.isMayorEdad());
    }

    @Test
    public void test2_NoValida_MenosCien() {
        Persona p = new Persona(-100);
        assertThrows(IllegalArgumentException.class, () -> p.isMayorEdad());
    }

    @Test
    public void test3_Valida1_Cero() {
        Persona p = new Persona(0);
        assertFalse(p.isMayorEdad());
    }

    @Test
    public void test4_Valida1_Diecisiete() {
        Persona p = new Persona(17);
        assertFalse(p.isMayorEdad());
    }

    @Test
    public void test5_Valida2_Dieciocho() {
        Persona p = new Persona(18);
        assertTrue(p.isMayorEdad());
    }

    @Test
    public void test6_Valida2_Cien() {
        Persona p = new Persona(100);
        assertTrue(p.isMayorEdad());
    }
}
