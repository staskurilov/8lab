package Classes;

import java.util.Objects;

public class Human {
    private String firstName;
    private int age;
    public void walk() {}
    public void talk() {}

    public Human(String firstName, int age) {
        this.firstName = firstName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Human human = (Human) o;
        return age == human.age && Objects.equals(firstName, human.firstName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, age);
    }
}