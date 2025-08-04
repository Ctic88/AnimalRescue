
import models.Animals;
import models.Adopter;
import models.Food;
import models.Activity;
import models.Doc;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Dark Side! We have Cookies!");
        System.out.println("Our animals, adopt you must!");

        Animals myDog = new Animals();
        Animals myCat = new Animals();


        myDog.type = "Dog";
        myDog.name = "Luke SkyBarker";
        myDog.age = 10;
        myDog.health = 8;
        myDog.hunger = 2;
        myDog.mood = 8;
        myDog.favoriteFood = "Cookies";
        myDog.favoriteActivity = "Playing with lightsabers";

        myCat.type = "Cat";
        myCat.name = "Chewbacca";
        myCat.age = 2;
        myCat.health = 9;
        myCat.hunger = 5;
        myCat.mood = 8;
        myCat.favoriteFood = "Tuna";
        myCat.favoriteActivity = "Chasing laser";


        Adopter person = new Adopter();
        person.name = "Darth Vader";
        person.money = 99999.99;


        Food dogFood = new Food();
        dogFood.name = "Dog Food";
        dogFood.price = 15.99;
        dogFood.quantity = 10;
        dogFood.inStock = true;

        Food catFood = new Food();
        catFood.name = "Cat Food";
        catFood.price = 8.99;
        catFood.quantity = 0;
        catFood.inStock = false;


        Activity saber = new Activity();
        saber.name = "Playing with lightsabers";
        Activity bowcaster = new Activity();
        bowcaster.name ="Launching explosive energy bolts";


        Doc vet = new Doc();
        vet.name = "Minch Yoda";
        vet.specialization = "Dogs & Cats";


        printAnimalInfo(myDog);
        printAnimalInfo(myCat);

        System.out.println("\nAdopter:");
        System.out.println("Name: " + person.name);
        System.out.println("Money: " + person.money + "Ron");

        System.out.println("\nFood Options:");
        printFoodInfo(dogFood);
        printFoodInfo(catFood);

        System.out.println("\nFavourite Activities:");
        System.out.println("\nDog- " + saber.name);
        System.out.println("Cat- " + bowcaster.name);

        System.out.println("\nVeterinarian:");
        System.out.println("Name: " + vet.name);
        System.out.println("Specialty: " + vet.specialization);
    }

    public static void printAnimalInfo(Animals animal) {
        System.out.println("\n" + animal.type + " Info:");
        System.out.println("Name: " + animal.name);
        System.out.println("Age: " + animal.age + " years old");
        System.out.println("Health: " + animal.health + "/10");
        System.out.println("Hunger: " + animal.hunger + "/10");
        System.out.println("Mood: " + animal.mood + "/10");
        System.out.println("Favorite Food: " + animal.favoriteFood);
        System.out.println("Favorite Activity: " + animal.favoriteActivity);
        System.out.println("May the paws be with you!");
    }

    public static void printFoodInfo(Food food) {
        System.out.println("\n" + food.name + ":");
        System.out.println("Price: " + food.price + "Ron");
        System.out.println("Available: " + food.quantity);
        System.out.println("In stock: " + (food.inStock ? "Yes" : "No"));
    }
}