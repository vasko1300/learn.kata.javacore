package ru.vasko1300.BasicModules;

public class K2_1_1_CarAndDriver {
    public static void main(String[] args){
        Car myCar = new Car("BMW", 11.0F);
        Driver myDriver = new Driver("John", myCar);
//        myCar.setDriver(myDriver);
        myDriver.driveByCar();
    }
    public static class Car {
        private String modelName; // марка машины
        private Float fuelQuantity; // количество топлива
        private Driver driver = null; // сидит ли кто в машине
        // constructor
        public Car (String modelName, Float fuelQuantity){
            this.modelName = modelName;
            this.fuelQuantity = fuelQuantity;
        }
        public void drive(Driver driver) {
            System.out.printf("Ну что %s, %s отвезет тебя куда угодно", driver.driverName, driver.car.modelName);
        }
        public void setDriver(Driver driver) {
            this.driver = driver;
        }
        // getters/setters
        public String getModelName() {
            return modelName;
        }
        public Float getFuelQuantity() {
            return fuelQuantity;
        }
        public Driver getDriver() {
            return driver;
        }
    }
    public static class Driver {
        private String driverName; // имя водителя
        private Car car; // машина водителя
        // constructor
        public Driver (String driverName, Car car){
            this.driverName = driverName;
            this.car = car;
            car.setDriver(this);
        }
        public void driveByCar() {
            if (car.getFuelQuantity() >= 10.0){
                System.out.println("Вроде права не забыл, ну поехали");
                car.drive(car.getDriver());
            } else if (car.getFuelQuantity() > 0.0) {
                System.out.println("Ох, доехать бы до заправки");
                car.drive(car.getDriver());
            } else {
                System.out.println("Сегодня я никуда не поеду");
            }
        }
        // getters/setters
        public String getDriverName() {
            return driverName;
        }
        public Car getCar() {
            return car;
        }
    }
}