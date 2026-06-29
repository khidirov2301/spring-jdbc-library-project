package dasturlash.uz;

import dasturlash.uz.controller.MainController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("dasturlash.uz");
        MainController mainController = context.getBean("mainController", MainController.class);
        mainController.start();

    }

}