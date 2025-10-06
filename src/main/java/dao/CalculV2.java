package dao;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class CalculV2 implements ICalcul {
    @Override
    public double getValue(){
        double value = 150;
        return value;
    }
}
