public class StringPractice {
    public static void main(String[] args) {

        String str1 = "Hello World";
        String str2 = "hello world";

        // 1. toLowerCase()
        System.out.println("Lowercase of str1: " + str1.toLowerCase());

        // 2. equalsIgnoreCase()
        System.out.println("Are str1 and str2 equal (ignore case)? " + str1.equalsIgnoreCase(str2));

        // 3. replace()
        System.out.println("Replace 'o' with 'x' in str1: " + str1.replace('o', 'x'));

        // 4. charAt()
        System.out.println("Character at index 4 in str1: " + str1.charAt(4));

        // 5. contains()
        System.out.println("Does str1 contain 'World'? " + str1.contains("World"));
    }
}
