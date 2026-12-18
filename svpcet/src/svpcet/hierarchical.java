package svpcet;

class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}
class Lion extends Animal {

    void roar() {
        System.out.println("Lion is roaring");
    }
}
class Cat extends Animal {

    void meow() {
        System.out.println("Cat is meowing");
    }
}
public class hierarchical {
    public static void main(String[] args) {
        Lion l = new Lion();
        l.eat();
        l.roar();
        Cat c = new Cat();
        c.eat();
        c.meow();
    }
}