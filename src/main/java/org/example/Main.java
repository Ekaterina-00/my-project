package org.example;

public class Main {
    public static void main(String[] args) {

        Programmer programmer = new Programmer("Анна",24,true,2,false);
        Programmer programmer1 = new Programmer("Иван",24,false,2,false);

        programmer1.teachJava(programmer);



    }
}