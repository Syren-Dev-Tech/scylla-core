package com.github.syren_dev_tech.scylla.utilities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Utility class for array operations.
 */
public class ArrayUtil {

    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private ArrayUtil() {}

    /**
     * Splits an array into n sub-arrays of equal size.
     *
     * @param <T>   The type of elements in the array.
     * @param array The array to be split.
     * @param n     The number of sub-arrays to split into.
     * @return A list containing the sub-arrays.
     */
    public static final <T> List<T[]> split(T[] array, int n) {
        int l = array.length;

        ArrayList<T[]> list = new ArrayList<>(n);

        int i = 0;
        int index = l / n;

        while (i < n) {
            list.add(Arrays.copyOfRange(array, index - l / n, index));
            i++;
            index += l / n;
        }

        return list;
    }
}
