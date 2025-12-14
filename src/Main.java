import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Organization> organizations = new ArrayList<>();

        InsuranceCompany insurance1 = new InsuranceCompany(
                "Reliable Protection", "Moscow, Lenin St. 10", 250, 50000000.0,
                15000, "IC-12345", 100000000.0
        );

        InsuranceCompany insurance2 = new InsuranceCompany(
                "Guarantor", "Saint Petersburg, Nevsky Ave. 50", 180, 35000000.0,
                8000, "IC-67890", 60000000.0
        );

        OilGasCompany oilGasCompany1 = new OilGasCompany(
                "RosOil Plus", "Tyumen, Industrial Ave. 25", 5000, 500000000.0,
                50000.0, 150, "OG-2023-001"
        );

        OilGasCompany oilGasCompany2 = new OilGasCompany(
                "GazProm Extraction", "Novy Urengoy, Geologists St. 1", 7500, 800000000.0,
                75000.0, 200, "OG-2023-002"
        );

        Factory factory1 = new Factory(
                "Metallurgical Plant #1", "Chelyabinsk, Lenin Ave. 100", 3000, 120000000.0,
                "Metallurgy", 500000.0, 8
        );

        Factory factory2 = new Factory(
                "Chemical Plant", "Perm, Chemists St. 15", 2200, 95000000.0,
                "Chemical Production", 300000.0, 5
        );

        organizations.add(insurance1);
        organizations.add(insurance2);
        organizations.add(oilGasCompany1);
        organizations.add(oilGasCompany2);
        organizations.add(factory1);
        organizations.add(factory2);

        System.out.println("List of all orgz:");
        for (Organization org : organizations) {
            System.out.println(org);
            System.out.println("----------------------------------------\n");
        }

        // полиморфизм:
        System.out.println("Calling abstract method calculateTax");
        System.out.println("========================================\n");
        for (Organization org : organizations) {
            System.out.printf("%s: Tax = %.2f RUB\n",
                    org.getName(), org.calculateTax());
        }
        System.out.println();

        // Search org by filter
        System.out.println("========================================");
        System.out.println("Searching some orgs based on filters");
        System.out.println("========================================\n");
        // ANNUAL REVENUE
        System.out.println("1. Organizations with annual revenue > 100 million RUB:");
        List<Organization> highRevenueOrgs = findByMinRevenue(organizations, 100000000.0);
        for (Organization org : highRevenueOrgs) {
            System.out.printf("   - %s (%.2f RUB)\n", org.getName(), org.getAnnualRevenue());
        }
        System.out.println();

        // EMPLOYEE COUNT
        System.out.println("2. Organizations with employee count > 2000:");
        List<Organization> largeCompanies = findByMinEmployees(organizations, 2000);
        for (Organization org : largeCompanies) {
            System.out.printf("   - %s (%d employees)\n", org.getName(), org.getEmployeeCount());
        }
        System.out.println();

        // only insurance companies
        System.out.println("3. Search for insurance companies:");
        List<Organization> insuranceCompanies = findByType(organizations, InsuranceCompany.class);
        for (Organization org : insuranceCompanies) {
            System.out.printf("   - %s\n", org.getName());
        }
        System.out.println();

        // by city name
        System.out.println("4. Organizations in Moscow:");
        List<Organization> moscowOrganizations = findByCity(organizations, "Moscow");
        for (Organization org : moscowOrganizations) {
            System.out.printf("   - %s (%s)\n", org.getName(), org.getAddress());
        }
        System.out.println();
        // ---

        // instanceof checkings
        System.out.println("========================================");
        System.out.println("INTERFACE METHODS INVOCATION");
        System.out.println("========================================\n");

        for (Organization org : organizations) {
            System.out.println("Processing: " + org.getName());
            System.out.println("Type: " + org.getOrganizationType());

            if (org instanceof FinancialReporting) {
                ((FinancialReporting) org).generateFinancialReport();
            } else {
                System.out.println("Financial report not required");
            }

            System.out.println();

            if (org instanceof EcologicalCertification) {
                ((EcologicalCertification) org).checkEcologicalCompliance();
            } else {
                System.out.println("Ecological cert not required");
            }

            System.out.println("\n========================================\n");
        }

        // stats
        System.out.println("Stat of organization: ");
        System.out.println("Total organizations: " + organizations.size());
        System.out.println("Insurance companies: " + countByType(organizations, InsuranceCompany.class));
        System.out.println("Oil and gas companies: " + countByType(organizations, OilGasCompany.class));
        System.out.println("Factories: " + countByType(organizations, Factory.class));
        System.out.printf("Total tax amount: %.2f RUB\n", calculateTotalTax(organizations));
    }

    public static List<Organization> findByMinRevenue(List<Organization> organizations, double minRevenue) {
        List<Organization> result = new ArrayList<>();
        for (Organization org : organizations) {
            if (org.getAnnualRevenue() >= minRevenue) {
                result.add(org);
            }
        }
        return result;
    }

    public static List<Organization> findByMinEmployees(List<Organization> organizations, int minEmployees) {
        List<Organization> result = new ArrayList<>();
        for (Organization org : organizations) {
            if (org.getEmployeeCount() >= minEmployees) {
                result.add(org);
            }
        }
        return result;
    }

    public static List<Organization> findByType(List<Organization> organizations, Class<?> type) {
        List<Organization> result = new ArrayList<>();
        for (Organization org : organizations) {
            if (type.isInstance(org)) {
                result.add(org);
            }
        }
        return result;
    }

    public static List<Organization> findByCity(List<Organization> organizations, String city) {
        List<Organization> result = new ArrayList<>();
        for (Organization org : organizations) {
            if (org.getAddress().contains(city)) {
                result.add(org);
            }
        }
        return result;
    }

    public static int countByType(List<Organization> organizations, Class<?> type) {
        int count = 0;
        for (Organization org : organizations) {
            if (type.isInstance(org)) {
                count++;
            }
        }
        return count;
    }

    public static double calculateTotalTax(List<Organization> organizations) {
        double total = 0;
        for (Organization org : organizations) {
            total += org.calculateTax();
        }
        return total;
    }
}