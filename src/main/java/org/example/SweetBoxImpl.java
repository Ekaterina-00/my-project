package org.example;

import java.util.ArrayList;
import java.util.Comparator;

public class SweetBoxImpl implements SweetBox{

    private ArrayList<Sweet> sweets = new ArrayList<>();

    @Override
    public void addSweet(Sweet sweet) {
        sweets.add(sweet);
    }

    @Override
    public void removeLast() {
        if (!sweets.isEmpty()) {
            sweets.remove(sweets.size() - 1);
        }
    }

    @Override
    public void removeByIndex(int index) {
        if (index >= 0 && index < sweets.size()) {
            sweets.remove(index);
        }
    }

    @Override
    public double getTotalWeight() {
        double total = 0;
        for (Sweet sweet : sweets) {
            total += sweet.getWeight();
        }
        return total;
    }

    @Override
    public double getTotalPrice() {
        double total = 0;
        for (Sweet sweet : sweets) {
            total += sweet.getPrice();
        }
        return total;
    }

    @Override
    public void printAllSweets() {
        if (sweets.isEmpty()) {
            System.out.println("Коробка пуста");
            return;
        }

        System.out.println("Сладости в коробке: ");
        for (int i = 0; i < sweets.size(); i++) {
            System.out.println((i + 1) + ". " + sweets.get(i));
        }

        System.out.printf("Общий вес: %.2fг", getTotalWeight());
        System.out.printf("Общая стоимость: %.2f руб", getTotalPrice());
    }

    @Override
    public void optimizeByWeight(double maxWeight) {
        sweets.sort(Comparator.comparingDouble(Sweet::getWeight));
        while (getTotalWeight() > maxWeight && !sweets.isEmpty()) {
            sweets.remove(0);
        }
    }

    @Override
    public void optimizeByPrice(double maxWeight) {
        sweets.sort(Comparator.comparingDouble(Sweet::getPrice));
        while (getTotalWeight() > maxWeight && !sweets.isEmpty()) {
            sweets.remove(0);
        }
    }
}
