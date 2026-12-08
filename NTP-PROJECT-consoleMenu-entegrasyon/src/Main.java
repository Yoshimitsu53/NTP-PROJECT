import ConsoleMenu.ConsoleMenu;
import subscription.SubscriptionService;

public class Main {
    public static void main(String[] args) {

        SubscriptionService servis = new SubscriptionService();

        ConsoleMenu menu = new ConsoleMenu(servis);

        menu.showMenu();
    }
}