package yaraSix;

public class Main {
    static void main(String[] args) {
//        Shape circle = new Circle();
//        Shape square = new Square();
//        circle.draw();
//        circle.info();
//        System.out.println("--------------------------");
//        square.draw();
//        square.info();
//
//        System.out.println("--------------------------");
//
//        Vehicle v1 = new Car();
//        v1.start();
//        System.out.println("--------------------------");
//        Vehicle v2 = new Bike();
//        v2.start();
//
//        System.out.println("--------------------------");
//
//        v1.stop();
//        v2.stop();

//        Animal dog = new Dog();
//        Animal cat = new Cat();
//        Animal cow = new Cow();
//
//        Animal[] animals = {new Dog() , new Cow() , new Cat()};
//
//        for (Animal a : animals){
//            a.makeSound();
//        }

        Calculator c1 = new Calculator();
        System.out.println(c1.add(4,4));
        System.out.println("******************");
        System.out.println(c1.add(1,2,3));
        System.out.println("*********************");
        System.out.println(c1.add(10.5,10.6));
    }
}
