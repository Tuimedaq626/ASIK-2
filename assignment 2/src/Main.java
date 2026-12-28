import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Yerkezhan", "Kutzhan", 3.5);
        Student s2 = new Student("Kamila", "Orazbekkyzy", 4.0);
        Student s3 = new Student("Kanatbek", "Segyzbayev", 2.0);
        Emplyee e1 = new Emplyee("Aiaru", "Duissenbay", "Programmer", 1000000);
        Emplyee e2 = new Emplyee("Erke", "Erzhan", "Student", 500000);

        ArrayList<Person> people = new ArrayList<>();
        people.add(s1);
        people.add(s2);
        people.add(s3);
        people.add(e1);
        people.add(e2);

        Collections.sort(people);
        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            String money = String.format(Locale.US, "%.2f", p.getPaymentAmount());
            System.out.println(p + " earns " + money + " tenge");
        }
    }
}
