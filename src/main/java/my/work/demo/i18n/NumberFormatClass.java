package my.work.demo.i18n;

import java.text.NumberFormat;
import java.util.Locale;

public class NumberFormatClass {
    static void main() {
        var number = 123456789.123456d;

        var numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(2);
        System.out.printf("Format for %s : %s \n", Locale.getDefault().getDisplayCountry(), numberFormat.format(number));

        Locale.setDefault(Locale.of("ro", "RO"));
        numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(2);
        System.out.printf("Format for %s : %s \n", Locale.getDefault().getDisplayCountry(), numberFormat.format(number));
    }
}
