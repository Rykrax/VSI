package dev.rykrax;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class JavaCore {

    private JavaCore() {}

    /**
     *
     * @param inputList   The list of input strings to process.
     * @param delimiter   The target character to filter by and retain at its last occurrence.
     * @param replacement The string to replace the substring after the last {delimiter}.
     * @return A list of formatted strings, or an empty list if {inputList} is null or empty.
     */
    public static List<String> formatStrings(List<String> inputList, char delimiter, String replacement) {
        if (inputList == null || inputList.isEmpty()) {
            return new ArrayList<>();
        }

        String safeReplacement = (replacement != null) ? replacement : "";

        return inputList.stream()
                .filter(str -> isValidTarget(str, delimiter))
                .map(str -> formatSingleItem(str, delimiter, safeReplacement))
                .collect(Collectors.toList());
    }

    private static boolean isValidTarget(String str, char delimiter) {
        return str != null && str.indexOf(delimiter) != -1;
    }

    private static String formatSingleItem(String item, char delimiter, String replacement) {
        int lastIndex = item.lastIndexOf(delimiter);
        String cleanPrefix = item.substring(0, lastIndex).replace(String.valueOf(delimiter), "");
        return cleanPrefix + delimiter + replacement;
    }
}