package org.example;

public class Main {

    public static void main(String[] args) {

        User user1 = new User();
        user1.setUsername("Nikolozi");
        user1.setPassword("Password123");
        user1.setAge(25);
        user1.validateUser();

        User user2 = new User();
        user2.setUsername("Nino");
        user2.setPassword("12345");
        user2.setAge(26);
        user2.validateUser();
    }
}