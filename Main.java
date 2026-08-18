import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

boolean debug = true;

public void main(String[] args) {
    System.out.println("Hello, World!");
    animal notHorse = new animal(5, 4, false, 20, "Skittles");
    System.out.println("Horseness of notHorse: " + isHorse(notHorse));

    animal horse = new animal(5, 4, true, 550, "Blaze");
    System.out.println("Horseness of horse: " + isHorse(horse));
    
    try {
    File file = new File("horseNames.csv");
    Scanner fileReader = new Scanner(file);
    while (fileReader.hasNextLine()) {
        horseNames.add(fileReader.nextLine());
    }
        fileReader.close();
        } catch (FileNotFoundException e) {
        System.out.println("An error occurred while reading horse names.");
        e.printStackTrace();
        }
    if (debug) {
        System.out.println(horseNames);
    }
}

ArrayList<String> horseNames = new ArrayList<>();

public float isHorse(animal animal) {
    float horseness = 0.0f;
    if (animal.age > 30) {
        horseness -= ((0.2) * (animal.age - 30));
    }
    if (animal.numLegs == 4) {
            horseness += 0.3;
        }
    if (animal.neigh == true) {
        horseness += 1.0;
    }
    if (animal.size > 500) {
        horseness += 0.2;
    }
    for (String name : horseNames) {
        if (animal.name.equalsIgnoreCase(name)) {
            horseness += 0.5;
            break;
        }
    }
    return horseness;
}
public class animal{
    private int age;
    private int numLegs;
    private boolean neigh;
    private int size;
    private String name;

    public animal(int age, int numLegs, boolean neigh, int size, String name) {
        this.age = age;
        this.numLegs = numLegs;
        this.neigh = neigh;
        this.size = size;
        this.name = name;
    }
}
