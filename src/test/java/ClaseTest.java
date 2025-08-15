//Aca me da error pero es necesario para que funcione
package service;


import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

public class ClaseTest {

    private ClaseA lista;

    @Before
    public void setUp() {
        lista = new ClaseA();
    }

    @Test
    public void testListaVacia() {
        assertEquals(true, lista.vacia());
    }

    @Test
    public void testListaNoVacia() {
        lista.agregar(8);
        assertEquals(false, lista.vacia());
    }
}
