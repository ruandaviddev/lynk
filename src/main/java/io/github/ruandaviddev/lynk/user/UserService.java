package io.github.ruandaviddev.lynk.user;


import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(User user){
        return userRepository.save(user);
    }
    public List<User> findAll(){
        return userRepository.findAll();
    }

    public String Login(String username, String password){
        return "O usuario " + username + " logou!";
    }
    //regras de negocio
}
