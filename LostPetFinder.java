import java.util.*;

// Base User class
abstract class User {
    protected int userId;
    protected String name;
    protected String email;

    public User(int userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    public abstract void displayInfo();
}

// Pet class
class Pet {
    private int petId;
    private String name;
    private String type;
    private String location;
    private String status; // Lost / Found

    public Pet(int petId, String name, String type, String location, String status) {
        this.petId = petId;
        this.name = name;
        this.type = type;
        this.location = location;
        this.status = status;
    }

    public int getPetId() {
        return petId;
    }

    public void updatePet(String name, String type, String location, String status) {
        this.name = name;
        this.type = type;
        this.location = location;
        this.status = status;
    }

    public void displayPet() {
        System.out.println("Pet ID: " + petId + ", Name: " + name + ", Type: " + type + ", Location: " + location + ", Status: " + status);
    }
}

// Owner class
class Owner extends User {
    private List<Pet> pets;

    public Owner(int userId, String name, String email) {
        super(userId, name, email);
        this.pets = new ArrayList<>();
    }

    public void addPet(Pet pet) {
        pets.add(pet);
        System.out.println("✅ Pet added successfully!");
    }

    public void updatePet(int petId, Scanner sc) {
        for (Pet pet : pets) {
            if (pet.getPetId() == petId) {
                System.out.print("Enter new Name: ");
                String name = sc.nextLine();
                System.out.print("Enter new Type: ");
                String type = sc.nextLine();
                System.out.print("Enter new Location: ");
                String location = sc.nextLine();
                System.out.print("Enter new Status (Lost/Found): ");
                String status = sc.nextLine();

                pet.updatePet(name, type, location, status);
                System.out.println("✅ Pet updated successfully!");
                return;
            }
        }
        System.out.println("❌ Pet ID not found!");
    }

    public void displayPets() {
        if (pets.isEmpty()) {
            System.out.println("No pets to display.");
        } else {
            for (Pet pet : pets) {
                pet.displayPet();
            }
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Owner ID: " + userId + ", Name: " + name + ", Email: " + email);
    }
}

// Main class
public class LostPetFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Owner owner = new Owner(1, "Monisha", "monisha@example.com");

        while (true) {
            System.out.println("\n--- 🐾 Lost Pet Finder Menu ---");
            System.out.println("1. Add Pet");
            System.out.println("2. Update Pet");
            System.out.println("3. Display All Pets");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter Pet ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Type (Dog/Cat/etc): ");
                    String type = sc.nextLine();
                    System.out.print("Enter Last Seen Location: ");
                    String location = sc.nextLine();
                    System.out.print("Enter Status (Lost/Found): ");
                    String status = sc.nextLine();

                    Pet pet = new Pet(id, name, type, location, status);
                    owner.addPet(pet);
                    break;

                case 2:
                    System.out.print("Enter Pet ID to update: ");
                    int petId = Integer.parseInt(sc.nextLine());
                    owner.updatePet(petId, sc);
                    break;

                case 3:
                    owner.displayPets();
                    break;

                case 4:
                    System.out.println("👋 Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
