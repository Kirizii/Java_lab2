import java.util.Scanner;

public class Lab2Strings {

    public static void main(String[] args) {

        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Введіть довжину слів для видалення: ");
            int wordLength = scanner.nextInt();
            scanner.nextLine();

            StringBuffer text = new StringBuffer(
                    "Simple приклад тексту, where слова of різних мов знаходяться разом."
            );

            System.out.println("\nПочатковий текст:");
            System.out.println(text);

            StringBuffer result = new StringBuffer();
            StringBuffer currentToken = new StringBuffer();
            StringBuffer currentLetters = new StringBuffer();

            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);

                if (!Character.isWhitespace(c)) {
                    currentToken.append(c);
                    if (Character.isLetter(c)) {
                        currentLetters.append(c);
                    }
                } else {
                    boolean kept = processToken(currentToken, currentLetters, result, wordLength);
                    if (kept) {
                        result.append(c);
                    }
                }
            }

            processToken(currentToken, currentLetters, result, wordLength);

            text = result;

            System.out.println("\nТекст після обробки:");
            System.out.println(text);

        } catch (Exception e) {
            System.out.println("Сталася помилка: " + e.getMessage());
        }
    }

    private static boolean processToken(
            StringBuffer token,
            StringBuffer letters,
            StringBuffer result,
            int wordLength) {

        if (token.isEmpty()) {
            return true;
        }

        boolean keep;

        if (letters.isEmpty()) {
            keep = true;
        } else {
            char firstLetter = letters.charAt(0);
            keep = !(letters.length() == wordLength && isConsonant(firstLetter));
        }

        if (keep) {
            result.append(token);
        }

        token.setLength(0);
        letters.setLength(0);

        return keep;
    }

    private static boolean isConsonant(char ch) {
        ch = Character.toLowerCase(ch);
        String vowels = "aeiouаеєиіїоуюя";
        return Character.isLetter(ch) && vowels.indexOf(ch) == -1;
    }
}
