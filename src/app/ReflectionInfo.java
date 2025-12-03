package app;

import app.annotation.Author;
import app.annotation.MethodInfo;
import app.utils.ArrayGenerator;
import app.utils.BinarySearch;
import app.utils.MergeSort;

import java.lang.reflect.Method;

public class ReflectionInfo {

    void informationAboutMethod() {
        Class<?>[] classes = {MergeSort.class, BinarySearch.class, ArrayGenerator.class,
                PrintResult.class, ArrayUtils.class};

        System.out.println("---- Інформація про методи ----");

        for (Class<?> clazz : classes) {
            System.out.println("Клас: " + clazz.getSimpleName());

            for (Method method : clazz.getDeclaredMethods()) {

                if (method.isAnnotationPresent(MethodInfo.class)) {
                    MethodInfo info = method.getAnnotation(MethodInfo.class);
                    System.out.println("  Метод: " + info.name());
                    System.out.println("  Тип повернення: " + info.returnType());
                    System.out.println("  Опис: " + info.description());
                }


                if (method.isAnnotationPresent(Author.class)) {
                    Author author = method.getAnnotation(Author.class);
                    System.out.println("  Автор: " + author.authorName() + " " + author.authorSurname());
                }

                System.out.println();
            }
        }
    }
}
