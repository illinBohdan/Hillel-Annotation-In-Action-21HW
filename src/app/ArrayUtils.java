package app;

import app.annotation.Author;
import app.annotation.MethodInfo;
import app.utils.MergeSort;

public class ArrayUtils {

    @MethodInfo(name = "mergeSort", returnType = "void",
            description = "Викликає метод сортування масиву та передає згенерований масив")
    @Author(authorName = "Bohdan", authorSurname = "Lazarchuk")
    public void mergeSort(int[] array) {

        new MergeSort().mergeSorting(array, 0, array.length-1);
    }
    @MethodInfo(name = "binarySearch", returnType = "void",
            description = "Викликає метод виведення в консоль шуканого числа")
    @Author(authorName = "Bohdan", authorSurname = "Lazarchuk")
    public void binarySearch(int[] array, int target) {
         new PrintResult().printResultBinarySearch(array, target);

    }

}
