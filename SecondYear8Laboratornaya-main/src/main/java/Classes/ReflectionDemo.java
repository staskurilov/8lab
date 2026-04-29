package Classes;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class ReflectionDemo {

    public static int countHumans(List<Object> objects) {
        int count = 0;
        for (Object obj : objects) {
            if (obj != null && Human.class.isAssignableFrom(obj.getClass())) {
                count++;
            }
        }
        return count;
    }


    public static List<String> getMethodNames(Object obj) {
        List<String> methodNames = new ArrayList<>();
        if (obj != null) {
            Method[] methods = obj.getClass().getMethods();
            for (Method method : methods) {
                methodNames.add(method.getName());
            }
        }
        return methodNames;
    }

    public static List<String> getSuperclassNames(Object obj) {
        List<String> superclassNames = new ArrayList<>();

        if (obj != null) {
            Class<?> currentClass = obj.getClass();
            while (currentClass != null) {
                superclassNames.add(currentClass.getName());
                currentClass = currentClass.getSuperclass();
            }
        }

        return superclassNames;
    }
}
