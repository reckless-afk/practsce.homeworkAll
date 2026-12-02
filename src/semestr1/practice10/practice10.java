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
        ShippingTariff[] tariffs = {
                new RoadTruckTariff(),
                new AirCargoTariff(),
                new RailFreightTariff()
        };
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

        System.out.println("Завдання 7");
        UiWidget[] pageElements = {
                new ButtonWidget("btn1", 120, 40, "Click me"),
                new TextInputWidget("input1", 200, 30, "Enter name"),
                new ProgressBarWidget("progress1", 300, 25, 75)
        };

        String page = createPage(pageElements);
        System.out.println(page);

        System.out.println("Завдання 8");
        IndustrialAsset[] assets = {
                new LinearDepreciationAsset("Верстат", 100_000, 10),
                new DecliningBalanceAsset("Прес", 200_000, 8, 0.2)
        };
        double total = 0;

         for (IndustrialAsset asset : assets) {
        double value = asset.getBookValueAfterYears(3);
        System.out.printf("%s: %.2f грн%n", asset.getName(), value);
        total += value;
    }
          System.out.printf("Сумарна залишкова вартість: %.2f грн%n", total);
        System.out.println("Завдання 9");
        Measurable[] items = {
                new BankVault(1200),
                new HighwayRoute(540),
                new CpuCore(3.6)
        };
        System.out.printf("Середнє значення: %.2f%n", computeAverage(items));

        System.out.println("Завдання 10");
        KineticBody body = new KineticBody(1500, 27.78);
        BatteryCell battery = new BatteryCell(11.1);

        System.out.println(body);
        System.out.println("Енергія: " + body.getEnergyJoules() + " Дж");
        System.out.println("Енергія: " + body.getEnergyKwh() + " кВт·год");

        System.out.println();

        System.out.println(battery);
        System.out.println("Енергія: " + battery.getEnergyJoules() + " Дж");
        System.out.println("Енергія: " + battery.getEnergyKwh() + " кВт·год");

        System.out.println("Завдання 11");
        AmphibiousRescueDrone drone = new AmphibiousRescueDrone("Дрон-1",
                500, 50, 50.4501, 30.5234);

        testFlight(drone);
        testDiving(drone);
        logPosition(drone);
    }

    public static void testFlight(Flyable f) {
        f.takeOff();
        System.out.println("Максимальна висота: " + f.getMaxAltitude() + " м");
    }

    public static void testDiving(Swimmable s) {
        s.dive(30);
        s.dive(100);
        System.out.println("Максимальна глибина: " + s.getMaxDepth() + " м");
    }

    public static void logPosition(GpsTrackable g) {
        System.out.println("Координати: " + g.getCoordinates());
    }





public static double computeAverage(Measurable[] items) {
    if (items.length == 0) {
        return 0;
    }

    double sum = 0;

    for (Measurable item : items) {
        sum += item.getMeasure();
    }

    return sum / items.length;
}







    public static Shape2D findMaxAreaShape(Shape2D[] shapes) {
        Shape2D max = shapes[0];

        for (Shape2D s : shapes) {
            if (s.getArea() > max.getArea()) {
                max = s;
            }
        }

        return max;
    }

    public static void broadcastAlert(NotificationSender[] senders, String message) {
        for (NotificationSender sender : senders) {
            System.out.println(sender.send(message));
        }
    }

    public static String createPage(UiWidget[] pageElements) {
        String page = "<html>\n<body>\n";

        for (UiWidget element : pageElements) {
            page += "    " + element.renderHtml() + "\n";
        }

        page += "</body>\n</html>";

        return page;
    }
}