package pdp.uz.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages = {"pdp.uz","pdp.uz.repository"})
public class AutoConfig {
}
