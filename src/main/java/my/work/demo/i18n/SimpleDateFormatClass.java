package my.work.demo.i18n;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleDateFormatClass {

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");

    static void main() throws ParseException {
        format();
        parse();
    }

    private static void format() {
        var dateObj = new Date();
        var dateStr = DATE_FORMAT.format(dateObj);
        System.out.println(dateStr);
    }

    private static void parse() throws ParseException {
        var dateStr = "11/12/2026";
        var dateObj = DATE_FORMAT.parse(dateStr);
        System.out.println(dateObj);
    }

}
