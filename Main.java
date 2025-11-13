import java.util.ArrayList;

//TIP Чтобы <b>запустить</b> код, нажмите <shortcut actionId="Run"/> или
// нажмите на значок <icon src="AllIcons.Actions.Execute"/> в поле.
public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<Person>();
        people.add(new Person("John", 45));
        people.add(new Person("Kate", 22));
        people.add(new Person("Bob", 32));

        people.sort(new PersonComparator());

        for(Person p: people){
            p.print();
        }

        System.out.println(people.get(0).compareTo(people.get(2)));
    }
}