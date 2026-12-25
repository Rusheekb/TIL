package lessons;

public class L26_Methods{
    public static void main(String[] args) {

        int age = 21;

        happyBirthday("Spongebob", age);
        System.out.println(square(3));
        System.out.println(cube(3));
        System.out.println(getFullName("Spongebob", "Squarepants"));

        if(ageCheck(age)){
            System.out.println("You may sign up");
        } else {
            System.out.println("You must be 18+ to sign up");
        }
    }
    static void happyBirthday(String name, int age){
        System.out.println("Happy Birthday to you");
        System.out.println("Happy Birthday to you");
        System.out.printf("Happy Birthday dear %s\n", name);
        System.out.println("Happy Birthday to you\n");
    }
    static double square(double number){
        return number * number;
    }
    static double cube(double number){
        return number * number * number;
    }
    static String getFullName(String first, String last){
        return first + " " + last;
    }
    static boolean ageCheck(int age){
        if(age >= 18){
            return true;
        } else {
            return false;
        } 
    }
}