// Name: Sarpong Ernestina
// Student ID: 22451011
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lecture moved to 2pm"));
        service.add(new SmsNotification("0209876543", "A".repeat(200)));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are ready. Check the portal."));
        service.add(new PushNotification("tok_abc12345", "Library closes early"));
        service.add(new EmailNotification("wrong-address", "Hello"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-15 09:00");
    }
}
