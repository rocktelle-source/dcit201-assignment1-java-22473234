// Name: Chantelle Rockson | Student ID: 22473234 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Dear student, please note that the DCIT 201 lab assessment has been "
                + "updated and all submissions must be uploaded to Sakai before the deadline with "
                + "your student ID clearly stated in every file header.";

        service.add(new SmsNotification("0241234567", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Lab schedule for next week."));
        service.add(new PushNotification("tok_9876543210", "New announcement from CS dept."));
        service.add(new SmsNotification("12345", "Invalid SMS recipient test."));

        double totalCost = service.sendAll();
        System.out.printf("Total valid notification cost: GHS %.2f%n", totalCost);

        service.scheduleAll("2026-12-28 08:00");
    }
}