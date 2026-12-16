// ==========================================
// 1. Abstraction & Encapsulation
// ==========================================

// Interface: defines what an object can do (a capability);
// it is stateless and represents an abstract contract.
interface Speakable {
    void speak();
}

// Concrete class: implements the interface and hides internal state with private (encapsulation).
class Dog implements Speakable {
    private String name; // Private field: cannot be modified directly from outside.

    public Dog(String name) {
        this.name = name;
    }

    @Override
    public void speak() {
        System.out.println(name + " 汪汪叫");
    }
}

class Cat implements Speakable {
    private String name;

    public Cat(String name) {
        this.name = name;
    }

    @Override
    public void speak() {
        System.out.println(name + " 喵喵叫");
    }
}

// ==========================================
// 2. Inheritance & Polymorphism
// ==========================================

// Abstract base class: expresses an is-a relationship and provides shared structure.
abstract class Animal {
    protected String type; // protected: accessible to subclasses.

    public Animal(String type) {
        this.type = type;
    }

    // Core of polymorphism: a base-class reference calls a method overridden by subclasses.
    public abstract void introduce(Speakable speaker);
}

// Subclass A: Pet
class Pet extends Animal {
    public Pet() {
        super("宠物");
    }

    @Override
    public void introduce(Speakable speaker) {
        System.out.println("--- " + type + " 自我介绍 ---");
        speaker.speak(); // Polymorphic call: behavior is chosen at runtime based on the actual object.
    }
}

// Subclass B: WildAnimal (overrides base behavior to demonstrate polymorphism).
class WildAnimal extends Animal {
    public WildAnimal() {
        super("野生动物");
    }

    @Override
    public void introduce(Speakable speaker) {
        System.out.println("--- " + type + " 警惕地发声 ---");
        speaker.speak(); // Same method call, different runtime behavior.
    }
}

// ==========================================
// 3. Applying SOLID Principles (DIP & OCP)
// ==========================================

// Dependency Inversion Principle (DIP): the high-level module depends on the
// Speakable abstraction rather than on concrete Dog/Cat classes.
// Open/Closed Principle (OCP): adding a new animal type only requires a new class;
// this class does not need to change.
class ZooKeeper {
    private final Speakable animalVoice; // Depends on abstraction, not concrete implementation.

    // Dependency Injection (DI): the concrete implementation is injected through the constructor.
    public ZooKeeper(Speakable animalVoice) {
        this.animalVoice = animalVoice;
    }

    // Polymorphic parameter: accepts any subclass of Animal.
    public void letAnimalIntroduce(Animal animal) {
        animal.introduce(this.animalVoice);
    }
}

// ==========================================
// 4. Demo / Entry Point (POC)
// ==========================================
public class AnimalSolidDemoEnglish {
    public static void main(String[] args) {
        // Scenario A: inject a dog's voice and process a pet.
        Speakable dogVoice = new Dog("旺财");
        ZooKeeper keeperA = new ZooKeeper(dogVoice);
        Animal pet = new Pet();
        keeperA.letAnimalIntroduce(pet); // Polymorphism: pass a Pet.

        System.out.println();

        // Scenario B: inject a cat's voice and process a wild animal
        // (no changes to ZooKeeper; open for extension).
        Speakable catVoice = new Cat("咪咪");
        ZooKeeper keeperB = new ZooKeeper(catVoice);
        Animal wild = new WildAnimal();
        keeperB.letAnimalIntroduce(wild); // Polymorphism: pass a WildAnimal.
    }
}
