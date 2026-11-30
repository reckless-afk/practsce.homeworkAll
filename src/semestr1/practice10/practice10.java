package semestr1.practice10;

public class practice10 {
    public static void main(String[] args) {
        System.out.println("Завдання 1");
        PaymentInstrument[] payments = {new BankCardInstrument("Іван")};
        double amount = 10_000;
        for (PaymentInstrument p : payments) {
            System.out.println(p.getPayerName() + ": " + p.processPayment(amount) + " грн");
        }
        System.out.println("Завдання 2");

        Shape2D[] shapes = {
                new CircleShape(5),
                new RectangleShape(4, 6),
                new EquilateralTriangleShape(10)
        };

        for (Shape2D s : shapes) {
            System.out.printf("%s: площа = %.2f, периметр = %.2f%n",
                    s.getClass().getSimpleName(),
                    s.getArea(),
                    s.getPerimeter());
        }

        Shape2D max = findMaxAreaShape(shapes);

        System.out.printf("Фігура з найбільшою площею: %s, площа = %.2f%n",
                max.getClass().getSimpleName(),
                max.getArea());

        System.out.println("Завдання 3");
        System.out.println(VectorMathOverload.norm(-5));
        System.out.println(VectorMathOverload.norm(3, 4));
        System.out.println(VectorMathOverload.norm(new double[]{1, 2, 2}));
        BinaryOperation[] operations = {new AddOp(), new MultiplyOp(), new HypotenuseOp()};

        for (BinaryOperation op : operations) {
            System.out.println(op.apply(3.0, 4.0));
        }
        System.out.println("Завдання 4");
        NotificationSender[] senders = {
                new EmailSender("ivan@example.com"),
                new SmsSender("Олена"),
                new TelegramBotSender("Максим")
        };
        broadcastAlert(senders, "Увага! Тривога!");

        System.out.println("Завдання 5");
        ShippingTariff[] tariffs =  {
                new RoadTruckTariff(),
                new AirCargoTariff(),
                new RailFreightTariff()};
        ShippingTariff cheapest = tariffs[0];
        for (ShippingTariff t : tariffs) {
            double cost = t.calculateCost(250, 600);
            System.out.println(t.getClass().getSimpleName() + ": " + cost + " грн");

            if (cost < cheapest.calculateCost(250, 600)) {
                cheapest = t;
            }
        }
        System.out.println("Найвигідніший: " + cheapest.getClass().getSimpleName());

        System.out.println("Завдання 6");
        DifferentiableFunction[] functions = {
                new QuadraticParabola(1, 2, 3),
                new NaturalLogFunction(1),
                new ExponentialGrowth(1, 0.5)
        };

        for (DifferentiableFunction function : functions) {
            System.out.printf("%s: f(2) = %.4f, похідна = %.4f%n",
                    function.getClass().getSimpleName(),
                    function.f(2.0),
                    function.derivativeAt(2.0));
        }

    }








    public static void broadcastAlert(NotificationSender[] senders, String alertText) {
        for (NotificationSender sender : senders) {
            System.out.println(sender.send(alertText));
        }
    }


    public static Shape2D findMaxAreaShape(Shape2D[] shapes) {
        if (shapes == null || shapes.length == 0) {
            throw new IllegalArgumentException("Масив фігур порожній");
        }
        Shape2D max = shapes[0];
        for (Shape2D s : shapes) {
            if (s.getArea() > max.getArea()) {
                max = s;
            }
        }
        return max;
    }
}