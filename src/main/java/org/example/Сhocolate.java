package org.example;

public class Сhocolate extends Sweet {

        private String chocolateType; //молочный, горький, белый

    public Сhocolate(String name, double weight, double price, String chocolateType) {
        super(name, weight, price);
        this.chocolateType = chocolateType;
    }

    @Override
    public String toString() {
        return "Шоколад(" +
                "тип шоколада='" + chocolateType + '\'' +
                ", название='" + name + '\'' +
                ", вес= " + weight +"г"+
                ", цена= " + price + "руб"+
                ')';
    }

//    @Override
//    public String uniqueValue() {
//        return "Тип шоколада: " + chocolateType;
//    }
}
