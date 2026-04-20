package io.github.ruandaviddev.lynk.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user-login")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String Login(){
        return userService.Login("Ruan", "2032");

    }
}
