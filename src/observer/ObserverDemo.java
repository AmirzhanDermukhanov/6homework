package observer;

public class ObserverDemo {

    public static void main(String[] args) {

        CurrencyExchange exchange = new CurrencyExchange();

        IObserver mobile = new MobileApp();
        IObserver website = new WebSite();
        IObserver email = new EmailSubscriber();

        exchange.addObserver(mobile);
        exchange.addObserver(website);
        exchange.addObserver(email);

        exchange.setRate("USD", 450.5);

        System.out.println("------");

        exchange.removeObserver(email);

        exchange.setRate("EUR", 500.2);
    }
}