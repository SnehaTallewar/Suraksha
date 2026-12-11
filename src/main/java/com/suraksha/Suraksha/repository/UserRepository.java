package com.suraksha.Suraksha.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.suraksha.Suraksha.model.Users;
public interface UserRepository extends JpaRepository<Users, Integer> {

    Optional<Users> findByUserEmail(String userEmail);

    Optional<Users> findByUserContact(String userContact);

}
