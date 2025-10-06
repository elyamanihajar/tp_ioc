package presentation;

import dao.ICalcul;
import metier.Gestion;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringAnnotation {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("dao","metier");
        ICalcul cal = context.getBean(ICalcul.class);
        System.out.println(cal.getValue());
        Gestion gest = context.getBean(Gestion.class);
        System.out.println(gest.calcul());

    }
}
