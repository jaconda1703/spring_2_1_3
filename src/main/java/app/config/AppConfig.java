package app.config;

import app.model.Dog;
import app.model.Timer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "app")
public class AppConfig {

    public static final String DOG_BEAN = "dog";
    public static final String TIMER_BEAN = "timer";

    @Bean(name = DOG_BEAN)
    public Dog getSay() {
        Dog dog = new Dog();
        return dog;
    }

    @Bean(name = "timer")
    public Timer getTime() {
        Timer timer = new Timer();
        return timer;
    }

}
