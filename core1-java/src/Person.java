public class Person {

    private String name;
    private int age;

    public Person() {
        name = "Ano";
        age = -1;
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void print() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Person) {
            Person p = (Person) obj;
            return this.age == p.age && this.name.equals(p.name);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }

    public static void main(String[] args) {

        Person p1 = new Person("pop", 21);
        p1.print();

        Person p2 = new Person();
        p2.print();

        System.out.println("HashCode of p1: " + p1.hashCode());

        System.out.println("p1: " + p1);

        System.out.println("p1 equals p2: " + p1.equals(p2));
    }
}