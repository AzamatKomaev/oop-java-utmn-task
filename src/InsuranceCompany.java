public class InsuranceCompany extends Organization implements FinancialReporting {
    protected int numberOfPolicies;
    protected String licenseNumber;
    protected double insuranceReserve;

    // default constructor
    public InsuranceCompany() {
        this("Insurance company", "Not set", 0, 0.0, 0, "No", 0.0);
    }

    // constructor with calling parent one
    public InsuranceCompany(String name, String address, int employeeCount, double annualRevenue,
                            int numberOfPolicies, String licenseNumber, double insuranceReserve) {
        super(name, address, employeeCount, annualRevenue);
        this.numberOfPolicies = numberOfPolicies;
        this.licenseNumber = licenseNumber;
        this.insuranceReserve = insuranceReserve;
    }

    public int getNumberOfPolicies() {
        return numberOfPolicies;
    }

    public void setNumberOfPolicies(int numberOfPolicies) {
        this.numberOfPolicies = numberOfPolicies;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public double getInsuranceReserve() {
        return insuranceReserve;
    }

    public void setInsuranceReserve(double insuranceReserve) {
        this.insuranceReserve = insuranceReserve;
    }

    @Override
    public double calculateTax() {
        return annualRevenue * 0.20;
    }

    @Override
    public String getOrganizationType() {
        return "Insurance company";
    }

    @Override
    public void generateFinancialReport() {
        System.out.println("Financial report of insurance company");
        System.out.println("Company: " + name);
        System.out.println("Number of policies: " + numberOfPolicies);
        System.out.println("Insurance reserve: " + insuranceReserve + " rub.");
        System.out.println("Tax to pay: " + calculateTax() + " rub.");
    }

    @Override
    public String toString() {
        return super.toString() + String.format("\nType: %s\nNumber of policies: %d\nLicence number: %s\nInsurance reserve: %.2f rub.",
                getOrganizationType(), numberOfPolicies, licenseNumber, insuranceReserve);
    }
}