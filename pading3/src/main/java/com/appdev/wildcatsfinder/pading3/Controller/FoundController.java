package com.appdev.wildcatsfinder.pading3.Controller;

import com.appdev.wildcatsfinder.pading3.Entity.FoundEntity;
import com.appdev.wildcatsfinder.pading3.Service.FoundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/found")
public class FoundController {

    @Autowired
    private FoundService fserv;

    // C - Create or Insert Found Item
    @PostMapping("/insertFound")
    public FoundEntity insertFound(@RequestBody FoundEntity found) {
        return fserv.insertFound(found);
    }

    // R - Read all Found Items
    @GetMapping("/getAllFound")
    public List<FoundEntity> getAllFound() {
        return fserv.getAllFound();
    }

    // U - Update a Found Item record
    @PutMapping("/updateFound")
    public FoundEntity updateFound(@RequestParam Long f_itemID, @RequestBody FoundEntity newFoundDetails) {
        return fserv.updateFound(f_itemID, newFoundDetails);
    }

    // D - Delete a Found Item record
    @DeleteMapping("/deleteFound")
    public String deleteFound(@RequestParam Long f_itemID) {
        return fserv.deleteFound(f_itemID);
    }
}
