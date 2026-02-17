package pdp.uz.repository;


import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;
import pdp.uz.entity.User;

@Component

public interface UserRepository extends CrudRepository<User,Integer> {

}
