// Name: Emmanuel Duah | Student ID: 22441053 | Question: Q3 (Polymorphism)

public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double regularHours = Math.min(160.0, hoursWorked);
        double overtimeHours = Math.max(0.0, hoursWorked - 160.0);
        return (regularHours * hourlyRate) + (overtimeHours * hourlyRate * 1.5);
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}