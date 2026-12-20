import java.time.*;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class DateTimeUtil
{
    /**
     * Prints today's date.
     */
    public static void printTodayDate()
    {
        LocalDate today = LocalDate.now();

        System.out.println(today);
    }

    /**
     * Parses a String into LocalDate and prints it.
     *
     * @param date the date in yyyy-MM-dd format
     */
    public static void parseDate(String date)
    {
        LocalDate parsedDate = LocalDate.parse(date);

        System.out.println(parsedDate);
    }

    /**
     * Calculates and prints age in years.
     *
     * @param birthDate the birthdate in yyyy-MM-dd format
     */
    public static void calculateAge(String birthDate)
    {
        LocalDate birth = LocalDate.parse(birthDate);
        LocalDate today = LocalDate.now();

        Period period = Period.between(birth, today);

        System.out.println("Age: " + period.getYears());
    }

    /**
     * Reads a date and adds 100 days to it.
     */
    public static void add100Days()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter date (yyyy-MM-dd):");

        String input = scanner.nextLine();

        LocalDate date = LocalDate.parse(input);

        LocalDate newDate = date.plusDays(100);

        System.out.println("New date: " + newDate);
    }

    /**
     * Prints the current system time.
     */
    public static void printCurrentTime()
    {
        LocalTime time = LocalTime.now();

        System.out.println("Current time: " + time);
    }

    /**
     * Prints the current time in Tokyo, New York and Yerevan.
     */
    public static void printWorldTimes()
    {
        ZonedDateTime tokyo = ZonedDateTime.now(
                ZoneId.of("Asia/Tokyo"));

        ZonedDateTime newYork = ZonedDateTime.now(
                ZoneId.of("America/New_York"));

        ZonedDateTime yerevan = ZonedDateTime.now(
                ZoneId.of("Asia/Yerevan"));

        System.out.println("Tokyo: " + tokyo);
        System.out.println("New York: " + newYork);
        System.out.println("Yerevan: " + yerevan);
    }

    /**
     * Converts a meeting time in Yerevan to London and Los Angeles.
     */
    public static void convertMeetingTime()
    {
        LocalDateTime meeting = LocalDateTime.parse(
                "2025-07-26T14:00");

        ZonedDateTime yerevanTime = meeting.atZone(
                ZoneId.of("Asia/Yerevan"));

        ZonedDateTime londonTime = yerevanTime.withZoneSameInstant(
                ZoneId.of("Europe/London"));

        ZonedDateTime losAngelesTime = yerevanTime.withZoneSameInstant(
                ZoneId.of("America/Los_Angeles"));

        System.out.println("Yerevan: " + yerevanTime);
        System.out.println("London: " + londonTime);
        System.out.println("Los Angeles: " + losAngelesTime);
    }

    /**
     * Calculates the difference between two LocalTime values.
     */
    public static void calculateTimeDifference()
    {
        LocalTime start = LocalTime.parse("08:00");
        LocalTime end = LocalTime.parse("15:45");

        Duration duration = Duration.between(start, end);

        System.out.println("Hours: " + duration.toHours());
        System.out.println("Minutes: " + duration.toMinutesPart());
    }

    /**
     * Checks whether the entered date is Saturday or Sunday.
     */
    public static void checkWeekend()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter date (yyyy-MM-dd):");

        String input = scanner.nextLine();

        LocalDate date = LocalDate.parse(input);

        DayOfWeek day = date.getDayOfWeek();

        if (day == DayOfWeek.SATURDAY ||
                day == DayOfWeek.SUNDAY)
        {
            System.out.println("Weekend");
        }
        else
        {
            System.out.println("Weekday");
        }
    }

    /**
     * Prints all available time zone IDs.
     */
    public static void printAllTimeZones()
    {
        Set<String> zones = new TreeSet<>(
                ZoneId.getAvailableZoneIds());

        for (String zone : zones)
        {
            System.out.println(zone);
        }
    }
}
