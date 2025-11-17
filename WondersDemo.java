// Parent Class
class SevenWonders {
    void displayInfo() {
        System.out.println("These are the Seven Wonders of the World:");
    }
}

// Subclass 1
class GreatWall extends SevenWonders {
    void displayInfo() {
        System.out.println("Great Wall of China - Located in China, built to protect the empire.");
    }
}

// Subclass 2
class Petra extends SevenWonders {
    void displayInfo() {
        System.out.println("Petra - Ancient rock-cut city in Jordan.");
    }
}

// Subclass 3
class ChristRedeemer extends SevenWonders {
    void displayInfo() {
        System.out.println("Christ the Redeemer - Huge statue located in Rio de Janeiro, Brazil.");
    }
}

// Subclass 4
class MachuPicchu extends SevenWonders {
    void displayInfo() {
        System.out.println("Machu Picchu - Incan citadel set high in the Andes Mountains of Peru.");
    }
}

// Subclass 5
class ChichenItza extends SevenWonders {
    void displayInfo() {
        System.out.println("Chichen Itza - Large Mayan city located in Mexico.");
    }
}

// Subclass 6
class RomanColosseum extends SevenWonders {
    void displayInfo() {
        System.out.println("Colosseum - Massive ancient amphitheater in Rome, Italy.");
    }
}

// Subclass 7
class TajMahal extends SevenWonders {
    void displayInfo() {
        System.out.println("Taj Mahal - White marble mausoleum located in Agra, India.");
    }
}

// MAIN CLASS
public class WondersDemo {
    public static void main(String[] args) {

        // Polymorphism: Parent reference, child objects
        SevenWonders[] wonders = {
            new GreatWall(),
            new Petra(),
            new ChristRedeemer(),
            new MachuPicchu(),
            new ChichenItza(),
            new RomanColosseum(),
            new TajMahal()
        };

        // Call all displayInfo() methods
        for (SevenWonders w : wonders) {
            w.displayInfo();
        }
    }
}
