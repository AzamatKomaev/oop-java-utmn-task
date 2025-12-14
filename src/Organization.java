public abstract class Organization {
    protected String name;
    protected String address;
    protected int employeeCount;
    protected double annualRevenue;

    public Organization() {
        this("Default", "Default", 0, 0.0);
    }

    public Organization(String name, String address, int employeeCount, double annualRevenue) {
        this.name = name;
        this.address = address;
        this.employeeCount = employeeCount;
        this.annualRevenue = annualRevenue;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    public void setEmployeeCount(int employeeCount) {
        this.employeeCount = employeeCount;
    }

    public double getAnnualRevenue() {
        return annualRevenue;
    }

    public void setAnnualRevenue(double annualRevenue) {
        this.annualRevenue = annualRevenue;
    }

    public abstract double calculateTax();
    public abstract String getOrganizationType();

    @Override
    public String toString() {
        return String.format("Organiation: %s\nAddress: %s\nAmount of employee: %d\nIncome per year: %.2f rub.",
                name, address, employeeCount, annualRevenue);
    }
}