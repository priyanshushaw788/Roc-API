package com.acciojob.RockApis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceClass {
    @Autowired
    private RepositoryClass repositoryClass;

    public String addTravelItem( TravelList item)
    {
        return repositoryClass.addTravelItem(item);
    }
    public List<String> getTravelItemList(Integer userId)
    {
           List<TravelList> travelLists=repositoryClass.getTravelListDetails(userId);
           //serice layer is to process/do me logic part
        List<String> placesToVisit = new ArrayList<>();
        for(TravelList travelList:travelLists)
        {
            placesToVisit.add(travelList.getPlaceName());
        }
        return placesToVisit;
   }
}
