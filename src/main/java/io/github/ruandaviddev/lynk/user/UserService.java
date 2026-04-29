package io.github.ruandaviddev.lynk.user;


import io.github.ruandaviddev.lynk.exceptions.InvalidUserException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static tools.jackson.databind.util.ClassUtil.name;

@Service
public class UserService {
    private final UserRepository repository;
    public UserService(UserRepository userRepository) {
        this.repository = userRepository;
    }


    public List<User> findAll(){
        return repository.findAll();
    }

    public void deleteUser(UUID id){
        //preciso implementar o delete aqui
    }

    public User createUser(UserDto userDto) throws InvalidUserException {
        User user = User.builder()
                .name(userDto.getName())
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .build();

        //preciso validar usuario antes de adicionar
        boolean exists = repository.existsUserByEmail(userDto.getEmail());

        if(exists){
            throw new InvalidUserException("User email already exists");
        }
        repository.save(user);
        return user;
    }



}
