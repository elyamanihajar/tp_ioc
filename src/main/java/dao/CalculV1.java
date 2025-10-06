package dao;

import org.springframework.stereotype.Component;

@Component
public class CalculV1 implements ICalcul {
    @Override
    public double getValue(){
        double value = 100;
        return value;
    }
    public CalculV1(){
        System.out.println("je suis un Spring Bean");
    }
}
