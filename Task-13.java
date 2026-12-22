QUESTION 1 -- Virtual Method


class Vehicle {

    public void startvehicle() {
        System.out.println("Vehicle is starting...");
    }

    public void stopvehicle() {
        System.out.println("Vehicle is stopping...");
    }
}

class Car extends Vehicle {

    public void startvehicle() {
        System.out.println("Car starts using push button.");
    }
}

class Bike extends Vehicle {

    public void startvehicle() {
        System.out.println("Bike starts using self-start.");
    }
}

public class virtualmethod {

    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        System.out.println("CAR DETAILS");
        v1.startvehicle();
        v1.stopvehicle();


        System.out.println("BIKE DETAILS");
        v2.startvehicle();
        v2.stopvehicle();
    }
}



-------------------------------------------------------------------------------------------------------------------------------------------------------

QUESTION 2 -- Abstract Method


abstract class Bank {

    abstract void deposit();
    abstract void withdraw();
    abstract void printtransaction();
}

class SBI extends Bank {

    void deposit() {
        System.out.println("SBI: Amount deposited successfully.");
    }

    void withdraw() {
        System.out.println("SBI: Amount withdrawn successfully.");
    }

    void printtransaction() {
        System.out.println("SBI: Transaction details displayed.");
    }
}

class ICICI extends Bank {

    void deposit() {
        System.out.println("ICICI: Amount deposited successfully.");
    }

    void withdraw() {
        System.out.println("ICICI: Amount withdrawn successfully.");
    }

    void printtransaction() {
        System.out.println("ICICI: Transaction details displayed.");
    }
}

public class abstractmethod {

    public static void main(String[] args) {

        Bank b1 = new SBI();
        Bank b2 = new ICICI();

        System.out.println("SBI BANK");
        b1.deposit();
        b1.withdraw();
        b1.printtransaction();

        System.out.println("ICICI BANK");
        b2.deposit();
        b2.withdraw();
        b2.printtransaction();
    }
}