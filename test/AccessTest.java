import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AccessTest {

    @org.junit.jupiter.api.Test
    void validUser() {
            Access access = new Access();
            boolean user1 = access.validUser("Miguel", "HolaAdios2");
            assertFalse(user1);
            boolean user2 = access.validUser("Miguel12345", "HolaAdios2");
            assertFalse(user2);
            boolean user3 = access.validUser("Miguel1", "HolaAdios2");
            assertTrue(user3);
            boolean user4 = access.validUser("Miguel28", "123456789T");
            assertTrue(user4);
            boolean user5 = access.validUser("123456H", "HolaAdios2");
            assertFalse(user5);
            boolean user6 = access.validUser("H123456", "mfirpñasjT");
            assertFalse(user6);
            boolean user7 = access.validUser("H123456", "1234567891");
            assertFalse(user7);
        }
    @Test
    void invalidUser() {
            Access access = new Access();
            boolean user1 = access.registro("Miguel", "HolaAdios2");
            assertTrue(user1);
            boolean userMiguel = access.registro("Miguel", "HolaAdios2");
            assertFalse(userMiguel);
            boolean user2 = access.registro("Antonio", "HolaAdios2");
            assertTrue(user2);
            boolean user3 = access.registro("Paco", "HolaAdios2");
            assertTrue(user3);
            boolean user4 = access.registro("Juan", "HolaAdios2");
            assertTrue(user4);
            boolean user5 = access.registro("Maria", "HolaAdios2");
            assertTrue(user5);
            boolean user6 = access.registro("Maria2", "HolaAdios2");
            assertTrue(user6);
            boolean user7 = access.registro("Paca", "HolaAdios2");
            assertTrue(user7);
            boolean user8 = access.registro("Nieves", "HolaAdios2");
            assertTrue(user8);
            boolean user9 = access.registro("Roberto", "HolaAdios2");
            assertTrue(user9);
            boolean user10 = access.registro("Maria Antonia", "HolaAdios2");
            assertTrue(user10);
            boolean user11 = access.registro("Miguel", "HolaAdios2");
            assertFalse(user11);
    }
    }