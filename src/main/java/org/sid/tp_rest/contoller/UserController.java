package org.sid.tp_rest.contoller;




import org.sid.tp_rest.model.User;
import org.sid.tp_rest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user/{p}")
    public User getUser(@PathVariable("p") Integer id) {
        return userService.getUser(id);
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getUsers();
    }

    @PostMapping("/add")
    public String addUtilisateur(@RequestBody User user) {
        return userService.addUser(user);
    }

    @PutMapping("/update/{p}")
    public String updateUser(@PathVariable("p") int id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/supp")
    public void supprimerUser(@RequestParam("p") Integer id) {
        userService.suppUser(id);
    }
}

