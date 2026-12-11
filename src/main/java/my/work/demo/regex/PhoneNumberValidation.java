package my.work.demo.regex;

public class PhoneNumberValidation {
    static void main() {
        System.out.println(PhoneNumberValidation.isValid("0123456789"));
        System.out.println(PhoneNumberValidation.isValid("01234567899"));
    }

    private static boolean isValid(String phoneNumber) {
        return phoneNumber.matches("^\\d{10}$");
    }

}
