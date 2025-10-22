package com.appdev.wildcatsfinder.pading3.Service;

import com.appdev.wildcatsfinder.pading3.Entity.LostEntity;
import com.appdev.wildcatsfinder.pading3.Repository.LostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LostService {

    @Autowired
    private LostRepository lrepo;

    // C - Create or Insert Lost Item
    public LostEntity insertLost(LostEntity lost) {
        return lrepo.save(lost);
    }

    // R - Read all Lost Items
    public List<LostEntity> getAllLost() {
        return lrepo.findAll();
    }

    // U - Update a Lost Item record
    public LostEntity updateLost(Long l_itemID, LostEntity newLostDetails) {
        LostEntity existingLost = lrepo.findById(l_itemID).orElse(null);

        if (existingLost != null) {
            existingLost.setL_itemTitle(newLostDetails.getL_itemTitle());
            existingLost.setL_itemDescription(newLostDetails.getL_itemDescription());
            existingLost.setL_itemLocation(newLostDetails.getL_itemLocation());
            existingLost.setL_itemDate(newLostDetails.getL_itemDate());
            return lrepo.save(existingLost);
        } else {
            return null;
        }
    }

    // D - Delete a Lost Item record
    public String deleteLost(Long l_itemID) {
        if (lrepo.existsById(l_itemID)) {
            lrepo.deleteById(l_itemID);
            return "Lost item with ID " + l_itemID + " has been deleted successfully.";
        } else {
            return "Lost item with ID " + l_itemID + " does not exist.";
        }
    }
}
