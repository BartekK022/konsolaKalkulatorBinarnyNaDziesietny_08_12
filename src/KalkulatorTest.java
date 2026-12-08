import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    public void testZamianaNaDziesietneJezeliZDziesietnego() {
        Assertions.assertEquals(10, Kalkulator.zamianaNaDziesietny("10", 10));
    }
    @Test
    public void testZamianaNaDziesietneJezeliZDwojkowego() {
        Assertions.assertEquals(23, Kalkulator.zamianaNaDziesietny("10111", 2));
    }
    @Test
    public void testZamianaNaDziesietneJezeliZSzesnastkowego() {
        Assertions.assertEquals(162, Kalkulator.zamianaNaDziesietny("A2", 16));
    }
    @Test
    public void testZamianaZDziesietnegoJezeliNaSystemDziesietny() {
        Assertions.assertEquals("10", Kalkulator.zamianaZSystemuDziesietnego(10, 10));
    }
    @Test
    public void testZamianaZDziesietnegoJezeliNaSystemDwojkowy() {
        Assertions.assertEquals("10111", Kalkulator.zamianaZSystemuDziesietnego(23, 2));
    }
    @Test
    public void testZamianaZDziesietnegoJezeliNaSystemSzestnastkowy() {
        Assertions.assertEquals("A2", Kalkulator.zamianaZSystemuDziesietnego(162, 16));
    }


}