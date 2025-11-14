package service;

import javax.jws.WebService;

@WebService(endpointInterface = "service.ICalculatrice")
public class Calculatrice implements ICalculatrice {
    public double somme(double a, double b) {
        return a + b;
    }

    public double multiplication(double a, double b) {
        return a * b;
    }

    public double soustraction(double a, double b) {
        return a - b;
    }

    public double division(double a, double b) {
        if (b == 0) throw new IllegalArgumentException("Division par zéro !");
        return a / b;
    }
}
