class FullTime extends Employee {
    double monthlySalary;

    FullTime(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    double calculatePay() {
        return monthlySalary;
    }
}