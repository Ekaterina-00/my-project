package org.example;

public class Main {
    public static void main(String[] args) {

        Programmer programmer = new Programmer("Анна",24,true,2,true);
        Programmer programmer1 = new Programmer("Иван",24,false,2,true);

        programmer.goWork();
        programmer1.goWork();

        programmer1.goSleep();
        programmer1.goWork();

        programmer1.teachJava(programmer);


    }
}