package org.example;

public class Main {
    public static void main(String[] args) {

        SweetBox box = new SweetBoxImpl();  //создание коробки

        box.addSweet(new Marmalade("Весёлые мишки", 95, 120, "сладкий"));
        box.addSweet(new Сhocolate("Milka", 95, 120, "молочный"));
        box.addSweet(new Сandy("Коровка", 150, 220, "с орехами"));
        box.addSweet(new Marmalade("Jelly Belly", 140, 190, "кислый"));
        box.addSweet(new Сandy("Алёнка", 245, 190, "с нугой"));
/*
        box.printAllSweets();
        box.removeByIndex(2);
        box.printAllSweets();
        */


        box.printAllSweets();//вывод информаци

        System.out.println("Добавление сладостей");
        box.addSweet(new Сhocolate("Ag",110,140, "белый"));
        box.addSweet(new Сandy("Красный Октябрь",110,140, "с нугой"));

        System.out.println("После добавления сладостей:");
        box.printAllSweets();

        //оптимизация по весу
        box.optimizeByWeight(467);
        box.printAllSweets();

        //оптимизацмя по цене
        box.optimizeByPrice(600);
        box.printAllSweets();
    }
}