import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Kacper" , LocalDate.of(2004,11,4));
        System.out.println(person);
    }
}
