package dateTimeApi;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.Duration;
import java.time.LocalDateTime;
public class DateAndTime {

    /*
AGENDA

1. Creating dates and Times
2. Manipulating Dates and Times
3. Working with Periods
4. Formatting Dates and Times
5. Parsing Dates and Times
*/

    public static void main (String args[]){ //main starts here

        /*
LocalDate
LocalTime
LocalDateTime
*/
        System.out.print("1. We print local date at ");
        System.out.println(LocalDate.now());

        System.out.print("2. We print local time ");
        System.out.println(LocalTime.now());

        System.out.print("3. We print local date and time now ");
        System.out.println(LocalDateTime.now());

        LocalDate date1 = LocalDate.of(2024, 2, 21);
        LocalDate date2 = LocalDate.of(2024, Month.FEBRUARY, 21);
        System.out.println(date1);
        System.out.println(date2);
        System.out.println("01-12-2026 Date and Time APIs");

        LocalTime time1 = LocalTime.of(6, 20);
        LocalTime time2 = LocalTime.of(6, 20, 16);
        LocalTime time3 = LocalTime.of(6, 20, 15, 200);

        System.out.println(time1);
        System.out.println(time2);
        System.out.println(time3);
        LocalDateTime dateTime2 = LocalDateTime.of(date1, time2);  
        System.out.println(dateTime2);

        LocalDate dates = LocalDate.of(2014, Month.JANUARY, 20); // Line 53 referring to this dates variable
        System.out.println(dates);
        System.out.println(dates.plusDays(2));
        System.out.println(dates.plusWeeks(2)); // 2014-02-03
        LocalTime times = LocalTime.of(5, 15);
        LocalDateTime datesTimes = LocalDateTime.of(dates, times);
        System.out.println(datesTimes);
        datesTimes = datesTimes.minusDays(1);
        System.out.println(datesTimes);
        datesTimes = datesTimes.minusHours(1);
        System.out.println(datesTimes);
        LocalDate dates1 = LocalDate.of(2020, 1, 20);
        LocalTime timee1 = LocalTime.of(5, 15);
        LocalDateTime datesTimes1 = LocalDateTime.of(LocalDate.of(2020, 1, 20), LocalTime.of(5, 15))
                                    .minusDays(1).minusHours(10).minusSeconds(30);
        System.out.println(datesTimes1);
        

        //3. Working with Periods
        //Period period = Period.ofMonths(1);
        Period period = Period.ofYears(1);
        Period customPeriod = Period.of(1, 0, 10);
        System.out.println(customPeriod);
        System.out.println(customPeriod);
        System.out.println(customPeriod);
        performAnimalEnrichment(LocalDate.of(2015, Month.JANUARY, 1), LocalDate.of(2015, Month.MARCH, 30), period);
         //4. Formatting Dates and Times
    System.out.println("Today: 10-12-2026");
    System.out.println(dates.getMonth());//this code line 92 is referencing line 53 why it didn't run?
    System.out.println(dates.getDayOfWeek());
    System.out.println(dates.getYear());
    DateTimeFormatter shortDateTime = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT);
    System.out.println("shortDateTime here");
    System.out.println(shortDateTime.format(datesTimes1));
    System.out.println(shortDateTime.format(dates));
   // System.out.println(shortDateTime.format(time1)); compiled fine but throws exception at execution
   System.out.println(datesTimes1.format(shortDateTime));
   DateTimeFormatter ofLocalizedTime = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
   //System.out.println(dates.format(ofLocalizedTime));
   System.out.println(datesTimes1.format(ofLocalizedTime));
   DateTimeFormatter pattern = DateTimeFormatter.ofPattern("MMMM dd, yyyy, hh:mm");
   System.out.println("pattern matching");
   System.out.println(pattern.format(datesTimes));
   System.out.println(pattern.format(datesTimes1));
    //5. Parsing Dates and Times
    DateTimeFormatter pattern1 = DateTimeFormatter.ofPattern("MM dd yyyy");
    LocalDate patternDate = LocalDate.parse("01 02 2015", pattern1);
    System.out.println(patternDate);

    } //main method ends here
    static void performAnimalEnrichment(LocalDate start, LocalDate end, Period period){
        LocalDate upto = start;
        while(upto.isBefore(end)){
            System.out.println("Give me new toy : " + upto);
            upto = upto.plus(period);
        } //Don't be dumb bro this method stops here and the code below and line 53 are all inisde the main mtd and not block on each
        System.out.println("09-12-2026");
        //Duration
        Duration minutes = Duration.ofMinutes(10);
        System.out.println(minutes);
       

        

    }
}