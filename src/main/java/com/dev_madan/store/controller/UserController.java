package com.dev_madan.store.controller;

import com.dev_madan.store.dtos.UserDto;
import com.dev_madan.store.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@AllArgsConstructor
@RequestMapping("/users")
@RestController
public class UserController {
    private final UserService userService;

    @GetMapping()
    public List<UserDto> getAllUser(@RequestParam(required = false) String sortOrder,
                                    @RequestParam(required = false) String sortBy){
        if(sortBy == null || !Set.of("name", "email").contains(sortBy)){
            sortBy = "name";
        }
        if(sortOrder == null || !Set.of("asc", "desc").contains(sortOrder)){
            sortOrder = "asc";
        }
        return userService.getAllUsers(sortBy, sortOrder);
    }

    @GetMapping("/{user_id}")
    public ResponseEntity<UserDto> getUserValue(@PathVariable String user_id){
        UserDto user = userService.getUser(user_id);
        return ResponseEntity.ok(user);
    }
}
