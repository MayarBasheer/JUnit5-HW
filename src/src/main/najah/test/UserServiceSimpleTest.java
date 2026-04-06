/*package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.UserService;

@DisplayName("UserService Tests")
public class UserServiceSimpleTest {

    private UserService userService = new UserService();

    @ParameterizedTest
    @DisplayName("Valid emails")
    @CsvSource({
        "user@test.com",
        "admin@gmail.com",
        "abc@xyz.org"
    })
    void testValidEmail(String email) {
        assertTrue(userService.isValidEmail(email));
    }

    @ParameterizedTest
    @DisplayName("Invalid emails")
    @CsvSource({
        "'plainText'",
        "'test@'",
        "'test.com'",
        "'@gmail'",
        "' '"
    })
    void testInvalidEmail(String email) {
        assertFalse(userService.isValidEmail(email));
    }

    @Test
    @DisplayName("Correct username and password")
    void testAuthenticateSuccess() {
        assertTrue(userService.authenticate("admin", "1234"));
        assertFalse(userService.authenticate("admin", "wrong"));
    }

    @Test
    @DisplayName("Wrong username or password")
    void testAuthenticateFailure() {
        assertFalse(userService.authenticate("user", "1234"));
        assertFalse(userService.authenticate("admin", "1111"));
    }

    @Test
    @Timeout(value = 300, unit = TimeUnit.MILLISECONDS)
    @DisplayName("Authentication finishes quickly")
    void testTimeout() {
        assertTrue(userService.authenticate("admin", "1234"));
    }
}*/