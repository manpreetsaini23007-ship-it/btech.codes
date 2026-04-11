import java.util.*;
import java.text.*;

public class currency_formatter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double payment = sc.nextDouble();

        Locale us = Locale.US;
        Locale india = new Locale("en", "IN");
        Locale china = Locale.CHINA;
        Locale france = Locale.FRANCE;

        NumberFormat nfUS = NumberFormat.getCurrencyInstance(us);
        NumberFormat nfIndia = NumberFormat.getCurrencyInstance(india);
        NumberFormat nfChina = NumberFormat.getCurrencyInstance(china);
        NumberFormat nfFrance = NumberFormat.getCurrencyInstance(france);

        System.out.println("US: " + nfUS.format(payment));
        System.out.println("India: " + nfIndia.format(payment));
        System.out.println("China: " + nfChina.format(payment));
        System.out.println("France: " + nfFrance.format(payment));
        sc.close();
    }
}

