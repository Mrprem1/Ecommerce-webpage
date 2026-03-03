package com.example;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

public class LoginTest {
    
    private Login login;
    private final String validUsername = "admin";
    private final String validPassword = "password123";
    
    @Before
    public void setUp() {
        login = new Login(validUsername, validPassword);
    }
    
    @Test
    public void testLoginInitialization() {
        assertNotNull("Login should be initialized", login);
        assertFalse("User should not be logged in initially", login.isLoggedIn());
    }
    
    @Test
    public void testValidateCredentialsWithValidCredentials() {
        boolean isValid = login.validateCredentials(validUsername, validPassword);
        assertTrue("Valid credentials should return true", isValid);
    }
    
    @Test
    public void testValidateCredentialsWithInvalidUsername() {
        boolean isValid = login.validateCredentials("wronguser", validPassword);
        assertFalse("Invalid username should return false", isValid);
    }
    
    @Test
    public void testValidateCredentialsWithInvalidPassword() {
        boolean isValid = login.validateCredentials(validUsername, "wrongpassword");
        assertFalse("Invalid password should return false", isValid);
    }
    
    @Test
    public void testValidateCredentialsWithBothInvalid() {
        boolean isValid = login.validateCredentials("wronguser", "wrongpassword");
        assertFalse("Both invalid should return false", isValid);
    }
    
    @Test
    public void testLoginWithValidCredentials() {
        boolean result = login.login(validUsername, validPassword);
        
        assertTrue("Login with valid credentials should return true", result);
        assertTrue("User should be logged in", login.isLoggedIn());
    }
    
    @Test
    public void testLoginWithInvalidCredentials() {
        boolean result = login.login(validUsername, "wrongpassword");
        
        assertFalse("Login with invalid credentials should return false", result);
        assertFalse("User should not be logged in", login.isLoggedIn());
    }
    
    @Test
    public void testLogout() {
        login.login(validUsername, validPassword);
        assertTrue("User should be logged in before logout", login.isLoggedIn());
        
        login.logout();
        
        assertFalse("User should be logged out after logout", login.isLoggedIn());
    }
    
    @Test
    public void testLogoutWhenNotLoggedIn() {
        login.logout();
        
        assertFalse("User should not be logged in", login.isLoggedIn());
    }
    
    @Test
    public void testIsLoggedIn() {
        assertFalse("Should not be logged in initially", login.isLoggedIn());
        
        login.login(validUsername, validPassword);
        assertTrue("Should be logged in after successful login", login.isLoggedIn());
        
        login.logout();
        assertFalse("Should not be logged in after logout", login.isLoggedIn());
    }
    
    @Test
    public void testGetUsername() {
        assertEquals("Username should match", validUsername, login.getUsername());
    }
    
    @Test
    public void testSetUsername() {
        login.setUsername("newuser");
        assertEquals("Username should be updated", "newuser", login.getUsername());
    }
    
    @Test
    public void testGetPassword() {
        assertEquals("Password should match", validPassword, login.getPassword());
    }
    
    @Test
    public void testSetPassword() {
        login.setPassword("newpassword");
        assertEquals("Password should be updated", "newpassword", login.getPassword());
    }
    
    @Test
    public void testSetLoggedIn() {
        login.setLoggedIn(true);
        assertTrue("isLoggedIn should be true after setLoggedIn(true)", login.isLoggedIn());
        
        login.setLoggedIn(false);
        assertFalse("isLoggedIn should be false after setLoggedIn(false)", login.isLoggedIn());
    }
}

