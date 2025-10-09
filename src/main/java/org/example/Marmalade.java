package org.example;

public class Marmalade extends Sweet {

    private String taste;//кислый, сладкий, острый

    public Marmalade(String name, double weight, double price, String taste) {
        super(name, weight, price);
        this.taste = taste;
    }

    @Override
    public String toString() {
        return "Мармелад (" +
                "вкус='" + taste + '\'' +
                ", название='" + name + '\'' +
                ", вес= " + weight +"г"+
                ", цена= " + price + "руб"+
                ')';
    }
    //    @Override
//    public String uniqueValue() {
//        return "Вкус мармелада:   " + taste;
//    }
}
