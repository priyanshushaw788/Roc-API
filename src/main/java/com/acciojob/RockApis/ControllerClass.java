package com.acciojob.RockApis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/travel")
public class ControllerClass {
    @Autowired
    private ServiceClass serviceClass;
    // ServiceClass serviceClass = new ServiceClass;//It is Equivalent to that
    @PostMapping("/addTravelItem")
    public String addTravelItem(@RequestBody TravelList travelList)
    {
      String ans=serviceClass.addTravelItem(travelList);
      return ans;
    }
    @GetMapping("/getTravelPlacesList")
    public List<String> getTravelPlacesList(@RequestParam("userId") Integer userId)
    {
        List<String> TravelPlaces= serviceClass.getTravelItemList(userId);
        return TravelPlaces;
    }

}
