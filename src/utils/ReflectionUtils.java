package utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionUtils {

    public static void inspect(Object obj) {

        Class<?> c = obj.getClass();

        System.out.println("Class name is: " + c.getName());

        Field[] fields = c.getDeclaredFields();
        System.out.println("List of fields:");
        for (int i = 0; i < fields.length; i++) {
            System.out.println("Field name: " + fields[i].getName());
        }

        Method[] methods = c.getDeclaredMethods();
        System.out.println("List of methods:");
        for (int i = 0; i < methods.length; i++) {
            System.out.println("Method name: " + methods[i].getName());
        }
    }
}
