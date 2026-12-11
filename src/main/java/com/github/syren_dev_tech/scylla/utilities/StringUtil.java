package com.github.syren_dev_tech.scylla.utilities;

import org.apache.commons.lang3.StringUtils;

/**
 * Utility class for string manipulation.
 */
public class StringUtil {
    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private StringUtil() {}

    /**
     * Capitalizes the first letter of every word in a space-separated string.
     *
     * @param str The string to process.
     * @return The string with each word capitalized.
     */
    public static final String wordCaps(String str) {
        String[] arr = str.split(" ");

        for (int i = 0; i < arr.length; i++)
            arr[i] = StringUtils.capitalize(arr[i]);

        return String.join(" ", arr);
    }

    /**
     * Replaces underscores with spaces and then applies word capitalization.
     *
     * @param str The string to process (e.g., "my_cool_item").
     * @return The processed string (e.g., "My Cool Item").
     */
    public static final String wordCapsRepl(String str) {
        return wordCaps(str.replace("_", " "));
    }
}
