class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Dog {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class OverrideAnimal{
    public static void main(String[] args) {

        Animal[] animals = {new Animal(), new Dog(), new Cat()};

        for (Animal a : animals) {
            for(int i=0;i<5;i++)
                a.sound();
        }
    }
}