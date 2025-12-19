public class CreditPaymentService {
    public double calculate(double s, double i, double n) {

        double a;

        a = s * (((i / 12 / 100) * Math.pow(1 + (i / 12 / 100), n)) / (Math.pow(1 + (i / 12 / 100), n) - 1));

        return (int) a;
    }
}
