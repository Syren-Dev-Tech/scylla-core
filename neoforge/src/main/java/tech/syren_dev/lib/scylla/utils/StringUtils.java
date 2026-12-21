package tech.syren_dev.lib.scylla.utils;

public class StringUtils {
    public static boolean isValid(String s) {
        return s != null && !s.isBlank();
    }
}
