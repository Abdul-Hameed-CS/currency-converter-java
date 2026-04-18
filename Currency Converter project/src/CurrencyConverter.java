import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CurrencyConverter {
    private final List<Currency> currencyList;

    public CurrencyConverter(String filePath) {
        currencyList = new ArrayList<>();
        loadCurrenciesFromFile(filePath);
    }

    private void loadCurrenciesFromFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length != 2) {
                    continue;
                }
                String currencyCode = parts[0].trim();
                double rate = Double.parseDouble(parts[1].trim());
                currencyList.add(new Currency("", currencyCode, rate));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public double convert(String fromCurrency, String toCurrency, double amount) {
        double fromRate = getRateByShortName(fromCurrency);
        double toRate = getRateByShortName(toCurrency);
        return (amount * toRate) / fromRate;
    }

    public double getExchangeRate(String fromCurrency, String toCurrency) {
        double fromRate = getRateByShortName(fromCurrency);
        double toRate = getRateByShortName(toCurrency);
        return toRate / fromRate;
    }

    public List<Currency> getCurrencyList() {

        return currencyList;
    }

    private double getRateByShortName(String shortName) {
        for (Currency currency : currencyList) {
            if (currency.getShortName().equalsIgnoreCase(shortName)) {
                return currency.getRate();
            }
        }
        return 1.0;
    }
}