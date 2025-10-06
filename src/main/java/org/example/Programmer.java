package org.example;

public class Programmer {
    public String name; // имя программиста
    public int age; // возраст программиста
    public boolean isHasTask; //  наличие активной задачи
    public int tiredness;  // уровень усталости
    public boolean isKnowJava; // - знает ли программист Java

    public Programmer(String name, int age, boolean isHasTask, int tiredness, boolean isKnowJava) {
        this.name = name;
        this.age = age;
        this.isHasTask = isHasTask;
        this.tiredness = tiredness;
        this.isKnowJava = isKnowJava;
    }
    //       - Если у программиста есть задача, вывести сообщение "[name] работает над задачей." и увеличить tiredness на 1
    //       - Если задачи нет, вывести сообщение "[name] не имеет активных задач, и пошел ее получать" и вызвать getTask()

    public void goWork() {
        if (isHasTask) {
            System.out.println(name + " работает над задачей");
            tiredness++;
        } else {
            System.out.println(name + " не имеет активных задач, и пошел ее получать");
            getTask();
        }
    }

     public void getTask(){
        isHasTask = true;
     }

     public void goSleep(){
         System.out.println(name + " идет спать");
         tiredness--;
     }
     public void finishTask(){
         isHasTask = false;
     }

     public void teachJava(Programmer anotherProgrammer) {
         if (anotherProgrammer.isKnowJava) {
             System.out.println(anotherProgrammer.name + " уже знает Java");
         } else if (this.isKnowJava) {
             anotherProgrammer.isKnowJava = true;
             System.out.println(name + " обучил " + anotherProgrammer.name + " языку Java ");
         } else {
             System.out.println(name + " не знает Java и не может обучить " + anotherProgrammer.name);
         }
     }

    @Override
    public String toString() {
        return "Programmer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", isHasTask=" + isHasTask +
                ", tiredness=" + tiredness +
                ", isKnowJava=" + isKnowJava +
                '}';
    }
}
