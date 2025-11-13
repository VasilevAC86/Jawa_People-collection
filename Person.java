public class Person implements Comparable<Person>{
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Person obj){
        return this.age - obj.getAge();
    }

    public int getAge() {
        return age;
    }

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void print(){
        System.out.println("Person name is " + this.name + " (person age is " + this.age + " years)");
    }
}
