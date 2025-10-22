package com.appdev.wildcatsfinder.pading3.Service;

import com.appdev.wildcatsfinder.pading3.Entity.FoundEntity;
import com.appdev.wildcatsfinder.pading3.Repository.FoundRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoundService {

    @Autowired
    private FoundRepository frepo;

    // C - Create or Insert Found Item
    public FoundEntity insertFound(FoundEntity found) {
        return frepo.save(found);
    }

    // R - Read all Found Items
    public List<FoundEntity> getAllFound() {
        return frepo.findAll();
    }

    // U - Update a Found Item record
    public FoundEntity updateFound(Long f_itemID, FoundEntity newFoundDetails) {
        FoundEntity existingFound = frepo.findById(f_itemID).orElse(null);

        if (existingFound != null) {
            existingFound.setF_itemTitle(newFoundDetails.getF_itemTitle());
            existingFound.setF_itemDescription(newFoundDetails.getF_itemDescription());
            existingFound.setF_itemLocation(newFoundDetails.getF_itemLocation());
            existingFound.setF_itemDate(newFoundDetails.getF_itemDate());
            return frepo.save(existingFound);
        } else {
            return null; // Could throw a custom exception if preferred
        }
    }

    // D - Delete a Found Item record
    public String deleteFound(Long f_itemID) {
        if (frepo.existsById(f_itemID)) {
            frepo.deleteById(f_itemID);
            return "Found item with ID " + f_itemID + " has been deleted successfully.";
        } else {
            return "Found item with ID " + f_itemID + " does not exist.";
        }
    }
}
