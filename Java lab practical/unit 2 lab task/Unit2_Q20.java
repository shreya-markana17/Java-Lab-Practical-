
abstract class Bank {
    abstract void rateOfInterest();
}

class SBI extends Bank {
    @Override
    void rateOfInterest() {
        System.out.println("SBI Interest Rate: 7%");
    }
}

class HDFC extends Bank {
    @Override
    void rateOfInterest() {
        System.out.println("HDFC Interest Rate: 8%");
    }
}

public class Unit2_Q20 {
    public static void main(String[] args) {
        SBI s = new SBI();
        HDFC h = new HDFC();

        s.rateOfInterest();
        h.rateOfInterest();
    }
}
