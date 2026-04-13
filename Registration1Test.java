/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.registration1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;

/**
 *
 * //Running tests for Registration1 Test
 */
public class Registration1Test {
    
    public Registration1Test() {
    }
    
    @BeforeEach
    public static void setUpClass() {
   // Resetting static variables before each test to ensure no state is carried over.
        Registration1.setFirstName("");
        Registration1.setLastname("");
        Registration1.setUserName("");
        Registration1.setCallNumber("");
        Registration1.setPassword("");
    
   }

    @BeforeAll
    public static void setUpClass() throws Exception {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of setFirstName method, of class Registration1.
     */
    @Test
    public void testSetFirstName() {
        System.out.println("setFirstName");
        String fname = "";
        Registration1.setFirstName(fname);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getFirstName method, of class Registration1.
     */
    @Test
    public void testGetFirstName() {
        System.out.println("getFirstName");
        String expResult = "";
        String result = Registration1.getFirstName();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setLastname method, of class Registration1.
     */
    @Test
    public void testSetLastname() {
        System.out.println("setLastname");
        String lname = "";
        Registration1.setLastname(lname);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getLastname method, of class Registration1.
     */
    @Test
    public void testGetLastname() {
        System.out.println("getLastname");
        String expResult = "";
        String result = Registration1.getLastname();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setUserName method, of class Registration1.
     */
    @Test
    public void testSetUserName() {
        System.out.println("setUserName");
        String username = "";
        Registration1.setUserName(username);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getUserName method, of class Registration1.
     */
    @Test
    public void testGetUserName() {
        System.out.println("getUserName");
        String expResult = "";
        String result = Registration1.getUserName();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setCallNumber method, of class Registration1.
     */
    @Test
    public void testSetCallNumber() {
        System.out.println("setCallNumber");
        String cellphonenumber = "";
        Registration1.setCallNumber(cellphonenumber);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getCellNumber method, of class Registration1.
     */
    @Test
    public void testGetCellNumber() {
        System.out.println("getCellNumber");
        String expResult = "";
        String result = Registration1.getCellNumber();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setPassword method, of class Registration1.
     */
    @Test
    public void testSetPassword() {
        System.out.println("setPassword");
        String passw0rd = "";
        Registration1.setPassword(passw0rd);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getPassword method, of class Registration1.
     */
    @Test
    public void testGetPassword() {
        System.out.println("getPassword");
        String expResult = "";
        String result = Registration1.getPassword();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class Registration1.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Registration1.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
