// ============================================================
// BÀI 2: EXTRACT AND EXPLAIN
// ============================================================

public class Main {

    // --- Hằng số thay thế magic number ---
    private static final double SOCIAL_INSURANCE_RATE   = 0.08;   // BHXH
    private static final double HEALTH_INSURANCE_RATE   = 0.015;  // BHYT
    private static final double PERSONAL_DEDUCTION      = 11_000_000;
    private static final double TAX_BRACKET_1_LIMIT     = 5_000_000;
    private static final double TAX_BRACKET_2_LIMIT     = 10_000_000;
    private static final double TAX_RATE_BRACKET_1      = 0.05;
    private static final double TAX_RATE_BRACKET_2      = 0.10;
    private static final double TAX_BRACKET_1_MAX_TAX   = 250_000;
    private static final double TAX_BRACKET_2_MAX_TAX   = 750_000;
    private static final double DISCOUNT_MEMBER         = 0.9;

    // --- Phương thức con: tính lương thực tế ---
    private static double calculateActualSalary(double baseSalary, int workDays, int totalDays) {
        return baseSalary * workDays / totalDays;
    }

    // --- Phương thức con: tính bảo hiểm ---
    private static double calculateInsurance(double actualSalary) {
        double socialInsurance = actualSalary * SOCIAL_INSURANCE_RATE;
        double healthInsurance = actualSalary * HEALTH_INSURANCE_RATE;
        return socialInsurance + healthInsurance;
    }

    // --- Phương thức con: tính thuế TNCN ---
    private static double calculateTax(double actualSalary, double insurance, double taxRate) {
        double taxableIncome = actualSalary - insurance - PERSONAL_DEDUCTION;
        if (taxableIncome <= 0) return 0;
        if (taxableIncome <= TAX_BRACKET_1_LIMIT) {
            return taxableIncome * TAX_RATE_BRACKET_1;
        } else if (taxableIncome <= TAX_BRACKET_2_LIMIT) {
            return TAX_BRACKET_1_MAX_TAX + (taxableIncome - TAX_BRACKET_1_LIMIT) * TAX_RATE_BRACKET_2;
        } else {
            return TAX_BRACKET_2_MAX_TAX + (taxableIncome - TAX_BRACKET_2_LIMIT) * taxRate;
        }
    }

    // --- Hàm chính sau refactor: chỉ gọi method con và in kết quả ---
    public static void printPayroll(String name, double baseSalary,
                                    int workDays, int totalDays,
                                    double taxRate, double bonus) {
        double actualSalary = calculateActualSalary(baseSalary, workDays, totalDays);
        double insurance    = calculateInsurance(actualSalary);
        double tax          = calculateTax(actualSalary, insurance, taxRate);
        double netSalary    = actualSalary - insurance - tax + bonus;

        System.out.println("=== BẢNG LƯƠNG ===");
        System.out.println("Nhân viên: "   + name);
        System.out.println("Lương cơ bản: " + baseSalary);
        System.out.println("Ngày công: "   + workDays + "/" + totalDays);
        System.out.println("Lương thực tế: " + actualSalary);
        System.out.println("Bảo hiểm: "   + insurance);
        System.out.println("Thuế TNCN: "  + tax);
        System.out.println("Thưởng: "     + bonus);
        System.out.println("Thực nhận: "  + netSalary);
    }

    // --- Hàm gốc (TRƯỚC refactor) để đối chiếu output ---
    public static void printPayrollOriginal(String name, double baseSalary,
                                             int workDays, int totalDays,
                                             double taxRate, double bonus) {
        System.out.println("=== BẢNG LƯƠNG ===");
        System.out.println("Nhân viên: " + name);

        double actualSalary = baseSalary * workDays / totalDays;
        double insurance = actualSalary * 0.08 + actualSalary * 0.015;
        double taxableIncome = actualSalary - insurance - 11000000;
        double tax = 0;
        if (taxableIncome > 0) {
            if (taxableIncome <= 5000000) tax = taxableIncome * 0.05;
            else if (taxableIncome <= 10000000) tax = 250000 + (taxableIncome - 5000000) * 0.10;
            else tax = 750000 + (taxableIncome - 10000000) * taxRate;
        }
        double netSalary = actualSalary - insurance - tax + bonus;

        System.out.println("Lương cơ bản: " + baseSalary);
        System.out.println("Ngày công: " + workDays + "/" + totalDays);
        System.out.println("Lương thực tế: " + actualSalary);
        System.out.println("Bảo hiểm: " + insurance);
        System.out.println("Thuế TNCN: " + tax);
        System.out.println("Thưởng: " + bonus);
        System.out.println("Thực nhận: " + netSalary);
    }

    public static void main(String[] args) {
        String name      = "Nguyen Van A";
        double base      = 20_000_000;
        int workDays     = 22;
        int totalDays    = 22;
        double taxRate   = 0.15;
        double bonus     = 1_000_000;

        System.out.println("======== TRƯỚC REFACTOR ========");
        printPayrollOriginal(name, base, workDays, totalDays, taxRate, bonus);

        System.out.println("\n======== SAU REFACTOR ========");
        printPayroll(name, base, workDays, totalDays, taxRate, bonus);
    }
}
