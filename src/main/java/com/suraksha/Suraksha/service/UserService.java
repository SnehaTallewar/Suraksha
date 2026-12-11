package com.suraksha.Suraksha.service;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.suraksha.Suraksha.model.Users;
import com.suraksha.Suraksha.repository.UserRepository;
@Service
public class UserService {
@Autowired
private UserRepository userRepository;
@Autowired
private PasswordEncoder passwordEncoder;
public Users register(String user_name , String user_contact , String user_email , String password ) {
	Users u = new Users();
	u.setUser_name(user_name);
	u.setUser_contact(user_contact);
	u.setUser_email(user_email);
	u.setUser_password(passwordEncoder.encode(password));
	return userRepository.save(u);
}
public Optional<Users> login(String identifier, String rawPassword) {
    Optional<Users> userOpt = identifier.contains("@")
            ? userRepository.findByUserEmail(identifier)
            : userRepository.findByUserContact(identifier);

    if (userOpt.isPresent() && passwordEncoder.matches(rawPassword, userOpt.get().getUser_password())) {
        return userOpt;
    }
    return Optional.empty();
}
public void updateLocation(Integer userId, Double lat, Double lng) {
    Users u = userRepository.findById(userId).orElseThrow();
    u.setCurrent_lat(lat);
    u.setCurrent_long(lng);
    userRepository.save(u);
}
public Users getUserById(Integer userId) {
    return userRepository.findById(userId).orElseThrow();
}
}
