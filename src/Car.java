public class Car {
    String name;
    String model;
    int price;
    String color;

    public Car(String name,String model,int price,String color){
        this.name = name;
        this.model = model;
        this.price = price;
        this.color = color;
    }
    void display(){
        System.out.println("Name is " + name + " Model is " + model + " and price is " + price);
        System.out.println("Color is " + color);
    }

    public static void main(String[] args) {
        Car c = new Car("TATA","Punch",1000000,"black");
        c.display();
        Car c1 = new Car("Hundai","creta",1200000,"White");
        c1.display();
    }
}
