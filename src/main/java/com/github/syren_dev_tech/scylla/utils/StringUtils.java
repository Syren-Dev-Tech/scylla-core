package com.github.syren_dev_tech.scylla.utils;

public class StringUtils {
    public static boolean isValid(String s) {
        return s != null && !s.isBlank();
    }
}
