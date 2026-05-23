
public class StringManager {

    public static String reverseString(String text) {

        String reversedText = "";

        for (int i = 0; i < text.length(); i++) {
            reversedText = text.charAt(i) + reversedText;
        }
        return reversedText;
    }

}
