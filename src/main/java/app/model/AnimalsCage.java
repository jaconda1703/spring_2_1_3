package app.model;

import app.config.AppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AnimalsCage {

    @Autowired
    @Qualifier(AppConfig.DOG_BEAN)
    private Animal animal;

    public void whatAnimalSay() {
        System.out.println("Say:");
        System.out.println(animal.toString());
        System.out.println("At:");
        System.out.println(timer.getTime());
        System.out.println("________________________");
    }

    @Autowired
    @Qualifier(AppConfig.TIMER_BEAN)
    private Timer timer;

    public Timer getTimer() {
        System.out.println("Прошло времени - " + timer.getTime());
        return timer;
    }




}
