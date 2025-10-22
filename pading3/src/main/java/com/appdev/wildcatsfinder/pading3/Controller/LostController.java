package com.appdev.wildcatsfinder.pading3.Controller;

import com.appdev.wildcatsfinder.pading3.Entity.LostEntity;
import com.appdev.wildcatsfinder.pading3.Service.LostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lost")
public class LostController {

    @Autowired
    private LostService lserv;

    // C - Create or Insert Lost Item
    @PostMapping("/insertLost")
    public LostEntity insertLost(@RequestBody LostEntity lost) {
        return lserv.insertLost(lost);
    }

    // R - Read all Lost Items
    @GetMapping("/getAllLost")
    public List<LostEntity> getAllLost() {
        return lserv.getAllLost();
    }

    // U - Update a Lost Item record
    @PutMapping("/updateLost")
    public LostEntity updateLost(@RequestParam Long l_itemID, @RequestBody LostEntity newLostDetails) {
        return lserv.updateLost(l_itemID, newLostDetails);
    }

    // D - Delete a Lost Item record
    @DeleteMapping("/deleteLost")
    public String deleteLost(@RequestParam Long l_itemID) {
        return lserv.deleteLost(l_itemID);
    }
}
