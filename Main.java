interface NotificationService {
    void send(String message);
}

class EmailNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Email send: " + message);
    }
}

class UserService {
    private final NotificationService notificationService;

    public UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void register(String name) {
        System.out.println("User registered: " + name);
        notificationService.send("Welcome " + name);
    }
}

class Main {
    public static void main(String args[]) {
        NotificationService service = new EmailNotificationService();
        UserService userService = new UserService(service);

        userService.register("Kunj");
    }
}