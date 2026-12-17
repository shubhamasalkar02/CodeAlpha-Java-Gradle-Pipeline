package org.example;

public class App {

    public String getGreeting() {
        return "Welcome to CodeAlpha Java Gradle Application!";
    }

    public static void main(String[] args) {
        App app = new App();

        System.out.println("================================");
        System.out.println(app.getGreeting());
        System.out.println("================================");
        System.out.println("Java Version : 21");
        System.out.println("Build Tool   : Gradle");
        System.out.println("Status       : Running Successfully!");
    }
}
