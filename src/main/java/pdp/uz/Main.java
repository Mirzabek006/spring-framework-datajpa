package pdp.uz;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import pdp.uz.config.AutoConfig;
import pdp.uz.entity.User;
import pdp.uz.repository.UserRepository;

public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AutoConfig.class);
        UserRepository userRepository = context.getBean(UserRepository.class);
        User user = User.builder()
                .name("Ali Valiyev")
                .build();
        userRepository.save(user);
        System.out.println("User saved"+user);
    }

}
