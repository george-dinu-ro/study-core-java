package my.work.demo.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidation {

    private static final String EMAIL_PATTERN = "^[a-zA-Z0-1_.-]+@[a-zA-Z0-1_.-]+$";

    static void main() {
        System.out.println(EmailValidation.isValidV1("my-email@yahoo.com"));
        System.out.println(EmailValidation.isValidV1("my*email@yahoo.com"));
        System.out.println(EmailValidation.isValidV2("my-email@yahoo.com"));
        System.out.println(EmailValidation.isValidV2("my*email@yahoo.com"));
    }

    private static boolean isValidV1(String email) {
        Pattern emailPattern = Pattern.compile(EMAIL_PATTERN);
        Matcher matcher = emailPattern.matcher(email);
        return matcher.matches();
    }

    private static boolean isValidV2(String email) {
        return email.matches(EMAIL_PATTERN);
    }

}
