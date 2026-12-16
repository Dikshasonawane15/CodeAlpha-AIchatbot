
import java.util.Scanner;

public class AIChatbot {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("          JAVA AI CHATBOT");
        System.out.println("==================================");
        System.out.println("Hello! I am your simple Java chatbot.");
        System.out.println("Type help for assistance.");
        System.out.println("Type bye to exit.");

        while (true) {

            System.out.print("\nYou: ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.isEmpty()) {
                System.out.println("Bot: Please type something.");
                continue;
            }

            if (input.equals("bye") || input.equals("exit")) {
                System.out.println("Bot: Goodbye! Have a great day.");
                break;
            }

            System.out.println("Bot: " + getResponse(input));
        }

        scanner.close();
    }

    public static String getResponse(String input) {

        if (input.equals("help")) {
            return "Ask me about Java, programming, or greetings.";

        } else if (input.contains("hello") || input.contains("hi")) {
            return "Hello! How can I help you today?";

        } else if (input.contains("your name")) {
            return "I am a simple Java chatbot.";

        } else if (input.contains("how are you")) {
            return "I am fine. Thank you for asking!";

        } else if (input.contains("java")) {
            return "Java is an object-oriented programming language.";

        } else if (input.contains("programming")) {
            return "Programming means giving instructions to a computer.";

        } else if (input.contains("thank")) {
            return "You are welcome!";

        } else {
            return "Sorry, I don't understand. Type help for assistance.";
        }
    }
}
