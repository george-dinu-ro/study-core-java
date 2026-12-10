package my.work.demo.i18n;

import java.util.Locale;
import java.util.stream.Stream;

public class LocaleClass {
    static void main() {
        showCurrentLocale();
        setCustomLocale();
        showCountryAndLanguage();
        showAllLocales();
        showAllCountries();
        showAllLanguages();
    }

    private static void showCurrentLocale() {
        System.out.println("Current Locale = " + Locale.getDefault());
    }

    private static void setCustomLocale() {
        Locale.setDefault(Locale.CANADA);
        System.out.println("Current Locale = " + Locale.getDefault());
    }

    private static void showCountryAndLanguage() {
        System.out.printf("%s : %s \n", Locale.getDefault().getDisplayCountry(), Locale.getDefault().getDisplayLanguage());
    }

    private static void showAllLocales() {
        Stream.of(Locale.getAvailableLocales()).forEach(System.out::println);
    }

    private static void showAllCountries() {
        Stream.of(Locale.getISOCountries()).forEach(System.out::println);
    }

    private static void showAllLanguages() {
        Stream.of(Locale.getISOLanguages()).forEach(System.out::println);
    }

}
