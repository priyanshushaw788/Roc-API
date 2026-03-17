package com.acciojob.RockApis;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
public class APIEndPoints {

    HashMap<Integer,User> userDb = new HashMap<>();

    @GetMapping("/getWeatherDetails")
    public String getWeatherDetails() {
        return "Todays weather was very windy and rainy";
    }
    @GetMapping("/calculateSum")
    public String calculateSum(@RequestParam("n1")Integer n1, @RequestParam("n2")Integer n2) {
        int sum = n1 + n2;
        return "The sum is: " + sum;
    }
@PostMapping("/signUpUser")
    public String signUpUser(@RequestBody User user ) {
        //I have got a user object
    // I need to save it inside a DB
    int primaryKey=user.getUserId();
    userDb.put(primaryKey, user);
    return "User "+user.getName()+" signed up successfully";
}
@GetMapping("/getUserById")
    public User getUserById(@RequestParam("userId") int id) {
    User user= userDb.get(id);
    return user;
    }
}
