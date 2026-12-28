package lessons;

public class L55_WrapperClasses{
    public static void main(String[] args) {
        
        //Integer a = new Integer(123); deprecated method no longer available

        // Autoboxing - modern method 
        Integer e = 123;
        Double f = 3.14;
        Character g = '$';
        Boolean h = true;
        
        // Unboxing - convert object back into primitive
        int x = e;
        double y = f;
        char z = g;
        boolean w = h;

        String a = Integer.toString(123);
        String b = Double.toString(3.14);
        String c = Character.toString('@');
        String d = Boolean.toString(false);

        String i = a + b + c + d;
        System.out.println(i);

        int j = Integer.parseInt("123");
        double k = Double.parseDouble("3.14");
        char l = "Pizza".charAt(0);
        boolean m = Boolean.parseBoolean("true");

        char letter = 'b';

        System.out.println(Character.isLetter(letter));
        System.out.println(Character.isUpperCase(letter));

    }
}
