package lab11;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SecurityTest {

    @Test
    public void testLoginEmptyUserId() {

        String userId = "";
        String password = "Freddy99";

        Security security = new Security();

        boolean actual = security.login(userId, password);
        boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testLoginEmptyPassword() {

        String userId = "James123";
        String password = "";

        Security security = new Security();

        boolean actual = security.login(userId, password);
        boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testLoginPasswordTooShort() {

        String userId = "James123";
        String password = "Abc123";

        Security security = new Security();

        boolean actual = security.login(userId, password);
        boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testLoginPasswordWithoutUppercase() {

        String userId = "James123";
        String password = "freddy123";

        Security security = new Security();

        boolean actual = security.login(userId, password);
        boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void testLoginValidCredentials() {

        String userId = "James123";
        String password = "Freddy99";

        Security security = new Security();

        boolean actual = security.login(userId, password);
        boolean expected = true;

        assertEquals(expected, actual);
    }
}
