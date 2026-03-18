package com.acciojob.RockApis;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
public class APIEndPointsController {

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
    @GetMapping("/getListOfPeople/{country}")
    public List<User> getListOfPeople(@PathVariable("country")String country) {
        List<User> ansList= new ArrayList<>();
        for(User user:userDb.values()){
            if(user.getCountry().equals(country)){
                ansList.add(user);
            }
        }
        return ansList;

    }
    @PutMapping("/updateUserInfo")
    public String updateUserInfo(@RequestBody User updatedUserDetails,@RequestParam("userId") Integer userId) {
        int  primaryKey=userId;
        userDb.put(primaryKey,updatedUserDetails);
        return "User with  "+userId+" updated successfully";
    }
    @DeleteMapping("/deleteUser/{name}")
    public String deleteUser(@PathVariable("name") String name) {

        for(int key:userDb.keySet()){
            if(name.equals(userDb.get(key).getName())){
                userDb.remove(key);
            }
        }
        return "User with  "+name+" deleted successfully";
    }
}
