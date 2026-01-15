package com.heritier.biblioteque.Controller;

import com.heritier.biblioteque.entity.Loan;
import com.heritier.biblioteque.entity.User;
import com.heritier.biblioteque.services.LoanService;
import com.heritier.biblioteque.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    private final LoanService loanService;

    UserController(UserService userService, LoanService loanService){
        this.userService = userService;
        this.loanService = loanService;
    }

    @PostMapping
    void createUser(@RequestBody User user){
        userService.addUser(user);
    }

    @GetMapping
    List<User> getAllUsers(){
        return userService.getAllUser();
    }

    @GetMapping("/{id}")
    User getUser(@PathVariable long id){
        return userService.getUserByID(id);
    }

    @DeleteMapping("/{id}")
    void dropUser(@PathVariable long id){
        userService.dropUser(id);
    }

    @GetMapping("/{id}/loans")
    List<Loan> getUserLoans(@PathVariable long id){
        return loanService.getUserLoans(id);
    }

    @PatchMapping("/{id}")
    void alterUser(
            @PathVariable long id,
            @RequestBody Map<String, Object> updates){
        userService.alterUser(id, updates);
    }



}
