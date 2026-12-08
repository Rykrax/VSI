package dev.rykrax;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList(
                "Java", "tran.the.dung@vsi-international.com", "d@ung@vsi-international.com"
        ));

        List<String> formatEmails = JavaCore.formatStrings(list, '@', "...");
        System.out.println(formatEmails);
    }


}