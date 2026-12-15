// Name: Emmanuel Duah | Student ID: 22441053 | Question: Q4 (Abstraction Test)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // Valid SMS (short)
        service.add(new SmsNotification("0241234567", "Lecture starts at 8:00 AM."));

        // Valid SMS longer than 160 characters (185 chars -> 2 blocks -> GHS 0.10)
        String longSms = "This is a long faculty announcement sent via SMS to remind all Level 200 "
                + "computer science students to submit their lab exercises and check the notice board "
                + "before Friday at noon.";
        service.add(new SmsNotification("0509876543", longSms));

        // Valid Email (message > 30 chars to test truncation)
        service.add(new EmailNotification("eduah@ug.edu.gh",
                "Welcome to DCIT 201 Programming I for the semester."));

        // Valid Push notification (not Schedulable)
        service.add(new PushNotification("tok_device_998877", "New grade posted on portal."));

        // Invalid recipient (bad email missing domain dot)
        service.add(new EmailNotification("invalid-email@ug", "This should fail validation."));

        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost (Valid Notifications): GHS %.2f%n%n", totalCost);

        System.out.println("Scheduling eligible valid notifications:");
        service.scheduleAll("2026-12-16 09:00");
    }
}