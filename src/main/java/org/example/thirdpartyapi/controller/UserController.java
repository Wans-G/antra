package org.example.thirdpartyapi.controller;

import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/users")
public class UserController {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String thridpartyURL = "https://jsonmock.hackerrank.com/api/article_users";

    @RequestMapping(value = "/user", params = "page")
    public ResponseEntity<List<UserDTO>> searchUserByPage(@RequestParam int page) {
        List<UserDTO> userDTOS = userService.getAllUsers();
        return new ResponseEntity<List<UserDTO>>(null, HttpStatus.OK);
    }
    @RequestMapping(value = "/user", params = "page=all")
    public ResponseEntity<List<UserDTO>> searchUserByAllPage() {
        List<UseerDTO> userDTOS = userService.getAllUsers();
        return new ResponseEntity<List<UserDTO>>(null, HttpStatus.OK);
    }
}