class Contractor extends Employee {
    int hoursWorked;
    double hourlyRate;

    Contractor(String name, int hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}