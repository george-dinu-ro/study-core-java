package my.work.demo.i18n;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

public class DateFormatClass {
    static void main() {
        var date = new Date();

        var locale = Locale.getDefault();
        var dateFormat = DateFormat.getDateInstance(DateFormat.FULL, locale);
        System.out.printf("%s : %s\n", locale.getDisplayCountry(), dateFormat.format(date));

        locale = Locale.of("ro", "RO");
        dateFormat = DateFormat.getDateInstance(DateFormat.FULL, locale);
        System.out.printf("%s : %s\n", locale.getDisplayCountry(), dateFormat.format(date));
    }

}
