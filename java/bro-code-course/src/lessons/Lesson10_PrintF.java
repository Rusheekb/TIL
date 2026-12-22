package lessons;

public class Lesson10_PrintF {
    public static void main(String[] args){

        // specifier-character
        String name = "Spongebob";
        char firstLetter = 'S';
        int age = 30;
        double height = 60.5;
        boolean isEmployed = true;

        System.out.printf("Hello %s\n", name);
        System.out.printf("Your name starts with %c\n", firstLetter);
        System.out.printf("You are %d years old\n", age);
        System.out.printf("You are %f inches tall\n", height);
        System.out.printf("Employed: %b\n", isEmployed);

        // .precision
        double price1 = 9.99;
        double price2 = 100.15;
        double price3 = -54.01;

        System.out.printf("%.1f\n", price1); // one decimal point
        System.out.printf("%.2f\n", price2); // two decimal points
        System.out.printf("%.3f\n", price3); // three decimal points

        // flags
        double price4 = 10000000.01;

            // + = output a plus
            System.out.printf("%+.1f\n", price1); // adds plus sign only if actually positive
            System.out.printf("%+.3f\n", price3); // still negative

            // , = comma grouping seperator
            System.out.printf(",.3f\n", price4); // adds comma for every 3 digits

            // ( = negative numbers are enclosed in ()
            System.out.printf("(.3f\n", price3); // still negative

            // space = display a minus if negative, space if positive
            System.out.printf("% .1f\n", price1); // space since positive
            System.out.printf("% .3f\n", price3); // minus since negative

        //width
        int id1 = 1;
        int id2 = 23;
        int id3 = 456;
        int id4 = 7890;

        System.out.printf("%04d\n", id1); // 0 padded to 4 digits: 0001
        System.out.printf("%04d\n", id2); // 0 padded to 4 digits: 0023
        System.out.printf("%04d\n", id3); // 0 padded to 4 digits: 0456
        System.out.printf("%04d\n", id4); // 0 padded to 4 digits: 7890

        System.out.printf("%4d\n", id1); // space padded to 4 digits:    1
        System.out.printf("%4d\n", id2); // space padded to 4 digits:   23
        System.out.printf("%4d\n", id3); // space padded to 4 digits:  456
        System.out.printf("%4d\n", id4); // space padded to 4 digits: 7890
        
    }
}