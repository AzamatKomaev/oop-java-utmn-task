public class OilGasCompany extends Organization implements FinancialReporting, EcologicalCertification {
    protected double dailyProduction;
    protected int numberOfWells;
    protected String extractionLicense;

    // default constructor
    public OilGasCompany() {
        this("Нефтегазовая компания", "Не указан", 0, 0.0, 0.0, 0, "Нет");
    }

    // constructor with calling parent one
    public OilGasCompany(String name, String address, int employeeCount, double annualRevenue,
                         double dailyProduction, int numberOfWells, String extractionLicense) {
        super(name, address, employeeCount, annualRevenue);
        this.dailyProduction = dailyProduction;
        this.numberOfWells = numberOfWells;
        this.extractionLicense = extractionLicense;
    }

    public double getDailyProduction() {
        return dailyProduction;
    }

    public void setDailyProduction(double dailyProduction) {
        this.dailyProduction = dailyProduction;
    }

    public int getNumberOfWells() {
        return numberOfWells;
    }

    public void setNumberOfWells(int numberOfWells) {
        this.numberOfWells = numberOfWells;
    }

    public String getExtractionLicense() {
        return extractionLicense;
    }

    public void setExtractionLicense(String extractionLicense) {
        this.extractionLicense = extractionLicense;
    }

    @Override
    public double calculateTax() {
        return annualRevenue * 0.30;
    }

    @Override
    public String getOrganizationType() {
        return "Oil&Gas Company";
    }

    @Override
    public void generateFinancialReport() {
        System.out.println("Financial report of oil&gas company");
        System.out.println("Company: " + name);
        System.out.println("Daily production: " + dailyProduction + " barrels");
        System.out.println("Number of wells: " + numberOfWells);
        System.out.println("Tax to pay: " + calculateTax() + " rub.");
    }

    @Override
    public void checkEcologicalCompliance() {
        System.out.println("Checking eco compliance...");
        System.out.println("Company: " + name);
        System.out.println("Number of wells: " + numberOfWells);
        System.out.println("Status: need to check eco compliance to ensure safety.");
    }

    @Override
    public String toString() {
        return super.toString() + String.format("\nType: %s\nDaily production: %.2f barrels\nNumber of wells: %d\nExtraction license: %s",
                getOrganizationType(), dailyProduction, numberOfWells, extractionLicense);
    }
}