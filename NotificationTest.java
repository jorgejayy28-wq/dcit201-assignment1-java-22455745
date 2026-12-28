// Name: Bawa Damian Ayinbila | Student ID: 22449896 | Question: Q4 (Abstraction)
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Your registration has been confirmed. Please visit the faculty office."));
        service.add(new SmsNotification("0559876543",
                "This SMS is intentionally longer than one hundred and sixty characters. The extra words demonstrate that the service charges GHS 0.05 for every one hundred and sixty characters or part of that amount. This sentence makes the complete message exceed the first message segment."));
        service.add(new EmailNotification("student@example.com",
                "Your assignment results are now available."));
        service.add(new PushNotification("tok_1234567890",
                "You have a new announcement."));
        service.add(new SmsNotification("12345",
                "This message has an invalid phone number."));
        service.add(new EmailNotification("invalid-email",
                "This email address is invalid."));

        double totalCost = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\nScheduling valid notifications:");
        service.scheduleAll("2026-12-30 09:00");
    }
}
