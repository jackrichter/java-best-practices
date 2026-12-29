package datatypes.datetime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/// # ***The new java time API from Java 8 should be always used. It is more readable and easier to use. Classes: LocalDate, DateTimeFormatter, Instant, ZonedDateTime and TimeZone***
public class DateTimeSample {

    public static void main(String[] args) throws ParseException {

        System.out.println("-- BAD PRACTICE: DATES --");
        badPracticeDate();

        System.out.println("\n-- GOOD PRACTICE: DATES --");
        goodPracticeDate();

        System.out.println("\n-- GOOD PRACTICE: TIME --");
        goodPracticeTime();
    }

    private static void badPracticeDate() throws ParseException {
        // outdated API before Java 8
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.set(2026, 11, 29);
        Date firstDate = calendar.getTime();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        System.out.println(dateFormat.format(firstDate));

        Date secondDate = dateFormat.parse("2022-05-09");
        calendar.setTime(secondDate);
        System.out.println("Day of week: " + calendar.get(Calendar.DAY_OF_WEEK));
    }

    private static void goodPracticeDate() {
        // new API from Java 8
        LocalDate firstDate = LocalDate.of(2026, 11, 29);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        System.out.println(formatter.format(firstDate));

        LocalDate secondDate = LocalDate.parse("2022-05-09", formatter);
        System.out.println("Day of month: " + secondDate.getDayOfMonth());
    }

    private static void goodPracticeTime() {
        // UTC (Coordinated Universal Time. Sweden: UTC+1 winter, UTC+2 summer)
        Instant nowUTC = Instant.now();
        System.out.println("Time now [UTC]: " + nowUTC);

        // local time
        ZonedDateTime nowInLocalTimeZone = ZonedDateTime.now();
        System.out.println("Time now [local]: " + nowInLocalTimeZone);

        // time in New York
        ZonedDateTime nowInNewYork = ZonedDateTime.now(TimeZone.getTimeZone("America/New_York").toZoneId());
        System.out.println("Time now [New York]: " + nowInNewYork);
    }
}

