import java.util.Scanner;

class MadLibGame
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Mad Lib Game");

        System.out.print("Enter Place Name: ");
        String place = scanner.nextLine();

        System.out.print("Enter adjective (for college): ");
        String adjective1 = scanner.nextLine();

        System.out.print("Enter adjective (for dress): ");
        String adjective2 = scanner.nextLine();

        System.out.print("Enter noun (for item): ");
        String noun1 = scanner.nextLine();

        System.out.print("Enter adjective (for friend): ");
        String adjective3 = scanner.nextLine();

        System.out.print("Enter friend name: ");
        String friend = scanner.nextLine();

        System.out.print("Enter adjective (for animal): ");
        String adjective4 = scanner.nextLine();

        System.out.print("Enter animal name: ");
        String animal = scanner.nextLine();

        System.out.print("Enter a verb: ");
        String verb1 = scanner.nextLine();

        System.out.print("Enter another verb: ");
        String verb2 = scanner.nextLine();

        System.out.print("Enter another verb: ");
        String verb3 = scanner.nextLine();

        System.out.print("Enter a food: ");
        String food = scanner.nextLine();

        System.out.print("Enter an adjective: ");
        String adjective5 = scanner.nextLine();

        System.out.print("Enter another adjective: ");
        String adjective6 = scanner.nextLine();

        System.out.print("Enter teacher name: ");
        String teacher = scanner.nextLine();

        System.out.println("\n_________ A Crazy Day at College _________\n");

        System.out.println("Today I went to " + place + " to attend my " + adjective1 + " college.");
        System.out.println("I was wearing my " + adjective2 + " dress and carrying a " + noun1 + ".");
        System.out.println("Suddenly my " + adjective3 + " friend " + friend + " came running and shouted.");
        System.out.println("Watch out! A " + adjective4 + " " + animal + " is behind you!");
        System.out.println("I quickly " + verb1 + " and dropped my " + noun1 + " on the floor.");
        System.out.println("Everyone in the " + place + " started to " + verb2 + ".");
        System.out.println("Then the " + animal + " began to " + verb3 + " loudly and eat " + food + ".");
        System.out.println("It was the most " + adjective5 + " thing I had ever seen!");
        System.out.println("In the end, my " + adjective6 + " teacher " + teacher + " arrived and saved the day.");
        System.out.println("We all laughed and said, \"What a crazy day at college!\"");

        scanner.close();
    }
}
