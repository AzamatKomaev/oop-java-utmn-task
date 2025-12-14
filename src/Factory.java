public class Factory extends Organization implements EcologicalCertification {
    protected String productionType;
    protected double annualProductionVolume;
    protected int numberOfProductionLines;

    // default constructor
    public Factory() {
        this(
                "Default factory",
                "Default factory address",
                0,
                0.0,
                "General production",
                0.0,
                0
        );
    }

    // constructor with calling parent one
    public Factory(String name, String address, int employeeCount, double annualRevenue,
                   String productionType, double annualProductionVolume, int numberOfProductionLines) {
        super(name, address, employeeCount, annualRevenue);
        this.productionType = productionType;
        this.annualProductionVolume = annualProductionVolume;
        this.numberOfProductionLines = numberOfProductionLines;
    }

    public String getProductionType() {
        return productionType;
    }

    public void setProductionType(String productionType) {
        this.productionType = productionType;
    }

    public double getAnnualProductionVolume() {
        return annualProductionVolume;
    }

    public void setAnnualProductionVolume(double annualProductionVolume) {
        this.annualProductionVolume = annualProductionVolume;
    }

    public int getNumberOfProductionLines() {
        return numberOfProductionLines;
    }

    public void setNumberOfProductionLines(int numberOfProductionLines) {
        this.numberOfProductionLines = numberOfProductionLines;
    }

    @Override
    public double calculateTax() {
        // Заводы платят 25% от дохода
        return annualRevenue * 0.25;
    }

    @Override
    public String getOrganizationType() {
        return "Factory";
    }

    @Override
    public void checkEcologicalCompliance() {
        System.out.println("Checking eco compliance...");
        System.out.println("Factory: " + name);
        System.out.println("Type of production: " + productionType);
        System.out.println("Number of production lines: " + numberOfProductionLines);
        System.out.println("Status: OK");
    }

    @Override
    public String toString() {
        return super.toString() + String.format("\nType: %s\nType of production: %s\nAnnual production volume: %.2f t\nNumber of production lines: %d",
                getOrganizationType(), productionType, annualProductionVolume, numberOfProductionLines);
    }
}