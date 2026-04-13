/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration1;

/**
 *
 * @author Student
 */
public class Login {
 
    private String firstName;
    private String lastName;
      private String cellPhoneNumber;
    // variables for checking login
    private String storedUserName;
    private String storedPassword;
   
   
    public Login(String fname, String lname)        {
        this.firstName = fname;
        this.lastName = lname;
    }
   
    public boolean checkUserName(String username)   {
        return username.contains("_") && username.length() <= 5;
    }
   
    public boolean checkPasswordComplexity(String password) {
        //password must be at least 8 characters, one capital lettar, one number, one special characters eg(!@#$%^&*?<>)
        boolean passwordOkay = false;
        boolean hasNumber = false;
        boolean hasCap = false;
        boolean hasChar =false;
        char current;
       
        if (password.length() >= 8)             {
            for (int i = 0; i < password.length(); i++)     {
                current = password.charAt(i);
               
                if (Character.isUpperCase(current))         {
                    hasCap = true;
                   
                }
           
                if  (Character.isDigit(current))            {
                    hasNumber = true;
                }
               
                if (!(Character.isLetterOrDigit(current)))   {
                    hasChar = true;
                }
            }
            if (hasNumber && hasCap && hasChar)           {
                passwordOkay = true;
            }
            return passwordOkay;
        }
        return false;
    }
   
    public boolean checkCellPhoneNumber(String number)          {
        //regex for international number ( e.g. +27xxxxxxxxx)
        String regex = "^\\+\\d{11,13}$";
        return number.matches(regex);
       
    }
   
    public String registerUser(String userName, String password, String cellNumber, String fName, String lName)     {
        StringBuilder message = new StringBuilder();
        this.firstName = fName;
        this.lastName = lName;
           
    if (!checkUserName(userName))       {
        return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
    }
   
    message.append("username successfully captured.\n");
   
    if (!checkPasswordComplexity(password))     {
        return " password is not correctly formatted;( please ensure that the password contains at least eight characters, a capital letter, a number and special character. ): ";
    }
    message.append("password successfully captured.\n");
   
    if (!checkCellPhoneNumber(cellNumber))         {
        return "Cell phone number incorrectly formatted or does not contain international code.";
    }
    message.append("cellphone number successfully added.\n");
   
    this.storedUserName = userName;
    this.storedPassword = password;
    this.cellPhoneNumber = cellNumber;
   
    System.out.println(message.toString());
   
    return "Registration successful.";
   
}

public boolean loginUser(String username, String password)      {
    return username.equals(this.storedUserName) && password.equals(this.storedPassword);
}

public String returnLoginStatus(String userName, String password)   {
   if (loginUser(userName, password))       {
        return "Welcome" + this.firstName + " " + this.lastName + ", it is great to see you again.";
   } else {
       return "Username or password incorrect, please try again." ;

   }

  }

   
   
 }
    

