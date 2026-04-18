public class Currency {
    private String country;
    private String shortName;
    private double rate;

    public Currency(String country, String shortName, double rate) {
        this.country = country;
        this.shortName = shortName;
        this.rate = rate;
    }

    public String getCountry() {

        return country;
    }

    public String getShortName() {

        return shortName;
    }

    public double getRate() {

        return rate;
    }

    @Override
    public String toString() {

        return country + " (" + shortName + ")";
    }
}
