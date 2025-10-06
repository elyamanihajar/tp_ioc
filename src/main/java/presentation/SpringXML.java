package presentation;

import dao.ICalcul;
import metier.IGestion;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringXML {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("SpringConfig.xml");
        ICalcul calcul = context.getBean(ICalcul.class);
        System.out.println(calcul.getValue());
        IGestion gestion = context.getBean(IGestion.class);
        System.out.println(gestion.calcul());
    }
}
