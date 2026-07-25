abstract class Plane{
    abstract void takeOff();
    abstract void fly();
    abstract void land();
}

class CargoPlane extends Plane {
    void takeOff() {
        System.out.println("CargoPlane is takingOff");
    }

    void fly() {
        System.out.println("CargoPlane is flying at low heights");
    }

    void land() {
        System.out.println("CargoPlane is landing");
    }
}

class PassengerPlane extends Plane {
    void takeOff() {
        System.out.println("PassengerPlane is takingOff");
    }

    void fly() {
        System.out.println("PassengerPlane is flying at medium heights");
    }

    void land() {
        System.out.println("PassengerPlane is landing");
    }
}

class FighterPlane extends Plane {
    void takeOff() {
        System.out.println("FighterPlane is takingOff");
    }

    void fly() {
        System.out.println("FighterPlane is flying at greater heights");
    }

    void land() {
        System.out.println("FighterPlane is landing");
    }
}
class Airport{
    static void permit (Plane ref){
        
        ref.takeOff();
        ref.fly();
        ref.land();
    }
}
class demo
{
    public static void main (String [] args)
    {
        CargoPlane cp= new CargoPlane();
        FighterPlane fp= new FighterPlane();
        PassengerPlane pp = new PassengerPlane();
        
        Airport.permit(cp);
        Airport.permit(pp);
        Airport.permit(fp);
        
    }
}