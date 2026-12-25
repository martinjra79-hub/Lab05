//Taichak chaiprakarn 680610749
import java.time.LocalDate;

public class Lab05 {
    public static void main(String[] args) {
        User john = new User("John", 1954, 2, 18);
        System.out.println(john.getInfo());

        Admin nicolas = new Admin("Nicolas", 1964, 1, 7);
        System.out.println(nicolas.getInfo());
        System.out.println(nicolas.getInfo(true));
        System.out.println(nicolas.getInfo(false));

        // Birthday test: today's month and day, in a previous year
        LocalDate today = LocalDate.now();
        User alice = new User("Alice", today.getYear() - 20,
                today.getMonthValue(), today.getDayOfMonth());
        Admin bob = new Admin("Bob", today.getYear() - 62,
                today.getMonthValue(), today.getDayOfMonth());

        System.out.println(alice.getBirthdayGreeting());
        System.out.println(bob.getBirthdayGreeting());
    }
}