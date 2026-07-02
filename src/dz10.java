public class dz10 {
    public static void task() {
        System.out.println("Задания 1–4");
        ElectricCar myCar = new ElectricCar("Tesla", "Model 3", 2023, 15);
        myCar.startEngine();
        myCar.checkBattery();
        myCar.stopEngine();

        System.out.println("Задание 5");
        ElectricCar nullCar = null;
        try {
            nullCar.startEngine();
        } catch (NullPointerException e) {
            System.out.println("Ошибка: объект автомобиля не создан!");
        }

        ElectricCar validCar = new ElectricCar("Nissan", "Leaf", 2022, 80);
        validCar.startEngine();

        System.out.println("Задание 6");

        CarData data = new CarData();
        data.setBrand("Ford");
        data.setModel("Focus");
        data.setYear(2018);
        CarService service = new CarService();
        service.printCarInfo(data);

        FunctionalCar funcCar = new FunctionalCar("BMW", "M5", 2021);
        funcCar.startAndPrintInfo();
        funcCar.stopEngine();
    }

    static class Car {
        protected String brand;
        protected String model;
        protected int year;

        public Car(String brand, String model, int year) {
            this.brand = brand;
            this.model = model;
            this.year = year;
        }

        public void startEngine() {
            System.out.println("Двигатель запущен");
        }

        public void stopEngine() {
            System.out.println("Двигатель остановлен");
        }
    }

    static class ElectricCar extends Car {
        private int batteryLevel;

        public ElectricCar(String brand, String model, int year, int batteryLevel) {
            super(brand, model, year);
            this.batteryLevel = batteryLevel;
        }

        @Override
        public void startEngine() {
            System.out.println("Электродвигатель запущен");
        }

        @Override
        public void stopEngine() {
            System.out.println("Электродвигатель остановлен");
        }

        public void checkBattery() {
            if (batteryLevel < 20) {
                System.out.println("Батарея разряжена, требуется зарядка");
            } else {
                System.out.println("Уровень заряда достаточный: " + batteryLevel + "%");
            }
        }
    }

    static class CarData {
        private String brand;
        private String model;
        private int year;

        public String getBrand() { return brand; }
        public void setBrand(String brand) { this.brand = brand; }
        public String getModel() { return model; }
        public void setModel(String model) { this.model = model; }
        public int getYear() { return year; }
        public void setYear(int year) { this.year = year; }
    }

    static class CarService {
        public void printCarInfo(CarData car) {
            if (car == null) {
                System.out.println("Автомобиль не найден");
                return;
            }
            System.out.println("Автомобиль: " + car.getBrand() + " " + car.getModel() + " (" + car.getYear() + ")");
        }
    }

    static class FunctionalCar {
        private String brand;
        private String model;
        private int year;
        private boolean isEngineRunning;

        public FunctionalCar(String brand, String model, int year) {
            this.brand = brand;
            this.model = model;
            this.year = year;
            this.isEngineRunning = false;
        }

        public void startAndPrintInfo() {
            isEngineRunning = true;
            System.out.println("[FunctionalCar] Двигатель запущен. Инфо: " + brand + " " + model + " (" + year + ")");
        }

        public void stopEngine() {
            isEngineRunning = false;
            System.out.println("[FunctionalCar] Двигатель остановлен");
        }
    }
}
