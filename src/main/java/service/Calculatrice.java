package service;
import jakarta.jws.WebService;

@WebService(endpointInterface = "service.Icalculatrice")
public class Calculatrice implements Icalculatrice {

    @Override
    public double somme(double a, double b) {
        return a + b;
    }

    @Override
    public double multiplication(double a, double b) {
        return a * b;
    }

    @Override
    public double soustraction(double a, double b) {
        return a - b;
    }

    @Override
    public double division(double a, double b) throws Exception {
        if (b == 0) {
            throw new Exception("Division par zéro impossible");
        }
        return a / b;
    }
}
