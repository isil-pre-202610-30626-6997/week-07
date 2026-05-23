
public class StringManager {

    public static String reverseString(String text) {

        String reversedText = "";

        for (int i = 0; i < text.length(); i++) {
            reversedText = text.charAt(i) + reversedText;
        }
        return reversedText;
    }

    public static int countCharacterAt(char character, String text){
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == character) count++;
        }
        return count;

    }

    public static int indexOf(String text, String subText) {

        return text.indexOf(subText);
    }

    public static String subString(String text, int index, int lenght) {
        return text.substring(index, index + lenght);
    }

    public static boolean isPalindrome(String text) {

        text = text.replace(" ", "");

        return text.equals(reverseString(text));
    }

}
