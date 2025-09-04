import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfryTest {

    @Test
    void testSzyfrujCezaremJezeliKluczMniejszyOdDlugosciTekstuAscii() {
        Assertions.assertEquals("def",Szyfry.szyfrujCezaremAscii("abc",3));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczMniejszyOdDlugosciTekstuUjemnyAscii() {
        Assertions.assertEquals("abc",Szyfry.szyfrujCezaremAscii("def",-3));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczMniejszyOdDlugosciTekstuUjemnyZZawijaniemAscii() {
        Assertions.assertEquals("xyz",Szyfry.szyfrujCezaremAscii("abc",-3));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczMniejszyOdDlugosciTekstuZZawijaniemAscii() {
        Assertions.assertEquals("abc",Szyfry.szyfrujCezaremAscii("xyz",3));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczWiekszyOdDlugosciTekstuAscii() {
        Assertions.assertEquals("efg",Szyfry.szyfrujCezaremAscii("abc",30));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczWiekszyOdDlugosciTekstuUjemnyAscii() {
        Assertions.assertEquals("abc",Szyfry.szyfrujCezaremAscii("efg",-30));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczMniejszyOdDlugosciTekstuZSpacjaAscii() {
        Assertions.assertEquals("d ef",Szyfry.szyfrujCezaremAscii("a bc",3));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczMniejszyOdDlugosciTekstuDuzeLiteryAscii() {
        Assertions.assertEquals("DEF",Szyfry.szyfrujCezaremAscii("ABC",3));
    }
}