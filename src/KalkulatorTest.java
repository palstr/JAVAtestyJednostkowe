import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void testSumaJezeliWynikCalkowity() {
        Assertions.assertEquals(5,Kalkulator.suma(2,3));
    }

    @Test
    void testSumaJezeliWynikRzeczywisty() {
        Assertions.assertEquals(5.4,Kalkulator.suma(2.4,3));
    }


    @Test
    void testPodzielJezeliWynikCalkowity(){
        Assertions.assertEquals(3,Kalkulator.podziel(12,4));
    }
    @Test
    void testPodzielJezeliWynikRzeczywistyParametryCalkowite(){
        Assertions.assertEquals(2.4,Kalkulator.podziel(12,5));
    }
    @Test
    void testPodzielJezeliWynikRzeczywistyParametryRzeczywisty(){
        Assertions.assertEquals(2.5,Kalkulator.podziel(12.5,5));
    }

    @Test
    void testCzyPierwszaJezeli1(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(1));
    }

    @Test
    void testCzyPierwszaJezeliZlozona(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(10));
    }
}