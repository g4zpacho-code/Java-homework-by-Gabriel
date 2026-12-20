public class StringUtil
{
    /**
     * Concatenates two String values.
     *
     * @param first the first String
     * @param second the second String
     * @return concatenated String
     */

    public static String concatenate(String first, String second)
    {
        return first + second;
    }

    /**
     * Concatenates two integers and a String.
     *
     * @param first the first integer
     * @param second the second integer
     * @param third the String value
     * @return concatenated String
     */

    public static String concatenate(int first, int second, String third)
    {
        return first + "" + second + third;
    }

    /**
     * Concatenates a String, an integer and another String.
     *
     * @param first the first String
     * @param second the integer value
     * @param third the second String
     * @return concatenated String
     */

    public static String concatenate(String first, int second, String third)
    {
        return first + second + third;
    }

    /**
     * Concatenates two Strings and two integers.
     *
     * @param first the first String
     * @param second the first integer
     * @param third the second integer
     * @param fourth the second String
     * @return concatenated String
     */

    public static String concatenate(String first, int second, int third, String fourth)
    {
        return first + second + third + fourth;
    }

    /**
     * Prints every word on a separate line.
     *
     * @param line the input String
     */

    public static void printWords(String line)
    {
        System.out.println(line.replaceAll("\\s+", "\n"));
    }

    /**
     * Reverses the given String.
     *
     * @param line the input String
     * @return reversed String
     */

    public static String reverse(String line)
    {
        StringBuilder result = new StringBuilder(line);
        return result.reverse().toString();
    }

    /**
     * Counts how many times a token occurs in a String.
     *
     * @param line the input text
     * @param token the substring to search for
     * @return number of occurrences
     */

    public static int countSubString(String line, String token)
    {
        if (line == null || token == null || token.isEmpty())
        {
            return 0;
        }

        int count = 0;
        int index = 0;

        while ((index = line.indexOf(token, index)) != -1)
        {
            count++;
            index += token.length();
        }

        return count;
    }

    /**
     * Converts a String to uppercase.
     *
     * @param line the input String
     * @return uppercase String
     */

    public static String toUpperCase(String line)
    {
        return line.toUpperCase();
    }

    /**
     * Converts a String to uppercase using StringBuilder.
     *
     * @param line the input String
     * @return uppercase String
     */

    public static String toUpperCaseBuilder(String line)
    {
        StringBuilder result = new StringBuilder(line);

        for (int i = 0; i < result.length(); i++)
        {
            result.setCharAt(i, Character.toUpperCase(result.charAt(i)));
        }

        return result.toString();
    }

    /**
     * Reads a String from the console and fills it with '*'
     * characters until its length reaches 20.
     *
     * @return the resulting String
     */

    public static String fillString()
    {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("Enter a String:");

        StringBuilder result = new StringBuilder(scanner.nextLine());

        while (result.length() < 20)
        {
            result.append('*');
        }

        System.out.println(result);

        return result.toString();
    }

    /**
     * Removes all 'a' characters from a String.
     *
     * @param line the input String
     * @return String without 'a' characters
     */

    public static String removeA(String line)
    {
        return line.replace("a", "");
    }

    /**
     * Removes all 'a' characters using StringBuilder.
     *
     * @param line the input String
     * @return String without 'a' characters
     */

    public static String removeABuilder(String line)
    {
        StringBuilder result = new StringBuilder(line);

        for (int i = result.length() - 1; i >= 0; i--)
        {
            if (result.charAt(i) == 'a')
            {
                result.deleteCharAt(i);
            }
        }

        return result.toString();
    }

    /**
     * Replaces all 'a' characters with '*' using String.
     *
     * @param line the input String
     * @return String with replaced characters
     */

    public static String replaceA(String line)
    {
        return line.replace('a', '*');
    }

    /**
     * Finds the longest word in a String.
     * Words are separated by spaces.
     *
     * @param line the input text
     * @return the longest word
     */

    public static String findLongestWord(String line)
    {
        String[] words = line.split("\\s+");

        String longest = "";

        for (String word : words)
        {
            String cleanedWord = word.replaceAll("[^a-zA-Z']", "");

            if (cleanedWord.length() > longest.length())
            {
                longest = cleanedWord;
            }
        }

        return longest;
    }

    /**
     * Finds the first occurrence of a substring.
     *
     * @param line the input text
     * @param c the substring to search for
     * @return the index of the first occurrence, or -1 if not found
     */

    public static int findIndex(String line, String c)
    {
        return line.indexOf(c);
    }

    /**
     * Prints a substring from the beginning through index n.
     *
     * @param line the input String
     * @param n the ending index (inclusive)
     */

    public static void printSubLine(String line, int n)
    {
        if (n >= 0 && n < line.length())
        {
            System.out.println(line.substring(0, n + 1));
        }
    }

    /**
     * Prints a substring from the beginning through index n
     * using StringBuilder.
     *
     * @param line the input StringBuilder
     * @param n the ending index (inclusive)
     */

    public static void printSubLine(StringBuilder line, int n)
    {
        if (n >= 0 && n < line.length())
        {
            System.out.println(line.substring(0, n + 1));
        }
    }

    /**
     * Checks whether a String is not null and not empty.
     *
     * @param line the input String
     * @return true if the String is not null and not empty
     */

    public static boolean isNotEmpty(String line)
    {
        return line != null && !line.trim().isEmpty();
    }

    /**
     * Splits a sentence by commas and finds the longest part.
     *
     * @param line the input sentence
     * @return the longest part of the sentence
     */

    public static String findLongestPart(String line)
    {
        String[] parts = line.split(",");

        String longest = "";

        for (String part : parts)
        {
            String current = part.trim();

            if (current.length() > longest.length())
            {
                longest = current;
            }
        }

        return longest;
    }
}
