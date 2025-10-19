package codes.antti.bluemaptowny;

import java.util.Arrays;

public class StringUtil {

    public static String nonEmpty(String s, String fallback) {
        return (s == null || s.isEmpty()) ? fallback : s;
    }

    public static String[] capWithMore(String[] arr, int max) {
        if (arr == null) return new String[0];
        if (arr.length <= max) return arr;
        String[] out = Arrays.copyOf(arr, max);
        out[max - 1] = "and more...";
        return out;
    }

    public static String safe(String s) {
        return s == null ? "" : s;
    }
}
