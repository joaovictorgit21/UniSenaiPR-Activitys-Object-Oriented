package Abstrata.ClassesAbstratas.src;

import java.util.ArrayList;

public class App {

    public static void main(String[] args) {
        ArrayList<Animal> zoo = new ArrayList<Animal>();

        zoo.add(new Macaco());
        zoo.add(new Peixe());

        for (Animal animal : zoo) {
            animal.emitirSom();
        }
    }
    
}
