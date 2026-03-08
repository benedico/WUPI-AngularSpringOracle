package es.aragon.wupi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import org.springframework.context.ConfigurableApplicationContext;

import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "es.aragon.wupi")
@EnableJpaRepositories(basePackages = "es.aragon.wupi.infrastructure.repository") // <--- ESTO ES LA CLAVE
public class Application {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
        // Esto imprimirá todos los beans que Spring ha creado
        for (String beanName : context.getBeanDefinitionNames()) {
            if (beanName.contains("Repository")) System.out.println(beanName);
        }
    }
}
