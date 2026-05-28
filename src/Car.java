public enum Car implements Driver{

    BMW(12000),
    MERCEDES(15000),
    TESLA(20000);

    private int price;

    Car(int price){
        this.price = price;
    }
    public int getPrice(){
        return price;
    }


    @Override
    public void drive() {

        switch (this) {

            case BMW:
                System.out.println("BMW быстро едет");
                break;

            case MERCEDES:
                System.out.println("Mercedes комфортный");
                break;

            case TESLA:
                System.out.println("Tesla электрическая машина");
                break;
        }
    }

    public static int totalPrice(){
        int sum = 0;

        for (Car car : Car.values()){
            sum += car.getPrice();
        }
        return sum;
    }

    public static void info(){
        for (Car car : Car.values()){
            System.out.println(car.name() + car.getPrice());
        }
    }
}
