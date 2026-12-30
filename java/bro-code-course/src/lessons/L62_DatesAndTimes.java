package lessons;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class L62_DatesAndTimes{
    public static void main(String[] args) {
        
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();
        Instant instant = Instant.now(); // UTC timestamp

        System.out.println(date);
        System.out.println(time);
        System.out.println(dateTime);
        System.out.println(instant);

        // Custom format
        LocalDateTime dateTime2 = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
        String newDateTime = dateTime2.format(formatter);
        System.out.println(newDateTime);

        // Custom date object
        LocalDate date2 = LocalDate.of(2026, 12, 25);
        System.out.println(date2);

        // Custom dateTime object
        LocalDateTime dateTime3 = LocalDateTime.of(2026, 12, 25, 12, 0, 0);
        System.out.println(dateTime3);

        // Compare custom dateTime object
        LocalDateTime dateTime4 = LocalDateTime.of(2027, 1, 1, 0, 0, 0);
        System.out.println(dateTime4);

        if(dateTime3.isBefore(dateTime4)){
            System.out.println(dateTime3 + " is earlier than " + dateTime4);
        } else if(dateTime3.isAfter(dateTime4)){
            System.out.println(dateTime3 + " is later than " + dateTime4);
        } else if(dateTime3.isEqual(dateTime4)){
            System.out.println(dateTime3 + " is equal to " + dateTime4);
        }

    }
}
