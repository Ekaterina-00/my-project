package org.example;

public class Сandy extends Sweet {

    private String filling; //с орехами, с сухофруктами, с нугой
    public Сandy(String name, double weight, double price, String filling) {
        super(name, weight, price);
        this.filling = filling;
    }

    @Override
    public String toString() {
        return "Конфеты(" +
                "начинка='" + filling + '\'' +
                ", название='" + name + '\'' +
                ", вес= " + weight +"г"+
                ", цена= " + price + "руб"+
                ')';
    }
}
