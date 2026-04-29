import Classes.Human;
import Classes.ReflectionDemo;
import Classes.Student;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ReflectionDemoTest {

    @Test
    void testCountHumansWithValidData() {
        Human person1 = new Human("Alice", 20);
        Human person2 = new Human("Bob", 21);
        Student student1 = new Student("Charlie",22,"fctmk");
        String nonHuman = "Not a Classes.Human";
        Integer number = 42;

        List<Object> objects = List.of(person1, person2, student1, nonHuman, number);

        int result = ReflectionDemo.countHumans(objects);

        assertEquals(3, result, "Количество объектов Human должно быть 3.");
    }

    @Test
    void testCountHumansWithEmptyList() {
        List<Object> objects = List.of();

        int result = ReflectionDemo.countHumans(objects);

        assertEquals(0, result, "Для пустого списка количество объектов Human должно быть 0.");
    }

    @Test
    void testCountHumansWithNoHumanInstances() {
        String nonHuman1 = "Not a Classes.Human";
        Integer number = 42;
        List<Object> objects = List.of(nonHuman1, number);

        int result = ReflectionDemo.countHumans(objects);

        assertEquals(0, result, "Когда нет объектов Human, количество должно быть 0.");
    }



    // класс для проверки
    class easyClass {
        public void easyMethod() {}
    }

    @Test
    void testGetMethodNamesWithValidObject() {
        String testObject = "Example String";

        List<String> methodNames = ReflectionDemo.getMethodNames(testObject);

        assertNotNull(methodNames, "Список методов не должен быть null.");
        assertFalse(methodNames.isEmpty(), "Список методов не должен быть пустым.");
        assertTrue(methodNames.contains("toString"), "Список должен содержать метод 'toString'.");
        assertTrue(methodNames.contains("length"), "Список должен содержать метод 'length'.");
    }

    @Test
    void testGetMethodNamesWithCustomClass() {
        easyClass customObject = new easyClass();

        List<String> methodNames = ReflectionDemo.getMethodNames(customObject);

        assertNotNull(methodNames, "Список методов не должен быть null.");
        assertTrue(methodNames.contains("easyMethod"), "Список должен содержать метод 'easyMethod'.");
    }




    @Test
    void testGetSuperclassNamesWithCustomClass() {
        Student student1 = new Student("John Doe", 20, "fctmk");

        List<String> superclassNames = ReflectionDemo.getSuperclassNames(student1);

        assertNotNull(superclassNames, "Список суперклассов не должен быть null.");
        assertEquals(3, superclassNames.size(), "Список должен содержать 3 класса (Student -> Human -> Object).");
        assertEquals("Classes.Student", superclassNames.get(0), "Первым классом должен быть Student.");
        assertEquals("Classes.Human", superclassNames.get(1), "Вторым классом должен быть Human.");
        assertEquals("java.lang.Object", superclassNames.get(2), "Третьим классом должен быть Object.");
    }


    @Test
    void testGetSuperclassNamesWithStandardClass() {
        String testString = "Test";

        List<String> superclassNames = ReflectionDemo.getSuperclassNames(testString);

        assertNotNull(superclassNames, "Список суперклассов не должен быть null.");
        assertEquals(2, superclassNames.size(), "Список должен содержать 2 класса (String -> Object).");
        assertEquals("java.lang.String", superclassNames.get(0), "Первым классом должен быть String.");
        assertEquals("java.lang.Object", superclassNames.get(1), "Вторым классом должен быть Object.");
    }
}