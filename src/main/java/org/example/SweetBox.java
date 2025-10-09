package org.example;

public interface SweetBox {
    void addSweet(Sweet sweet);
    void removeLast();
    void removeByIndex(int index);
    double getTotalWeight();
    double getTotalPrice();
    void printAllSweets();
    void optimizeByWeight(double maxWeight);
    void optimizeByPrice(double maxWeight);

}
