package com.example.demo.web.rest;

import com.example.demo.entity.User;
import com.example.demo.entity.UserDTO;
import com.example.demo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class UserResource {
    private final UserService userService;

    public UserResource(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    public ResponseEntity create(@RequestBody User user){
        if (userService.existsByLogin(user.getLogin())){
            return new ResponseEntity("Bu logib mavjud", HttpStatus.BAD_REQUEST);
        }
        if (checkPasswordLength(user.getPassword())){
            return new ResponseEntity("Password uzunligi 4 dan kam",HttpStatus.BAD_REQUEST);
        }
        User result=userService.save(user);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/register")
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        return ResponseEntity.ok(userService.findAllUsers());
    }
    @PutMapping("/users/{id}/activate")
    public ResponseEntity<UserDTO> activateUser(@PathVariable Long id){
        User user= userService.activateUser(id);

        UserDTO dto=new UserDTO();
        dto.setId(user.getId());
        dto.setLogin(user.getLogin());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setActivated(user.getActivated());
        dto.setRoles(
                user.getRoles().stream()
                        .map(role -> role.getName())
                        .collect(Collectors.toSet())
        );
        return ResponseEntity.ok(dto);
    }


    private Boolean checkPasswordLength(String password){
        return password.length() <=4;
    }
}
