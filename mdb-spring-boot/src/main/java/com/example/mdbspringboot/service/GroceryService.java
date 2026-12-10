package com.example.mdbspringboot.service;

import com.example.mdbspringboot.model.GroceryItem;
import com.example.mdbspringboot.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Service
public class GroceryService {

    @Autowired
    private ItemRepository repo;

    public GroceryItem addItem(GroceryItem item){
        return repo.save(item);
    }

    public List<GroceryItem> searchItems(String keyword){ //the user will type the item
        return repo.findByNameContainingIgnoreCase(keyword);
    }

    public  List<GroceryItem> getItemsByCategory(String category){
        return repo.findByCategory(category);
    }

    public GroceryItem getItemById(Long id)
    {
        //return repo.findById(id).orElse(new GroceryItem()); // THIS ALSO RUNS FINE BUT IT WOULD RETURN EMPTY GROCERYITEM OBJECT
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Item not found with id "+id));
    }
    public void deleteItem(Long id) //user passes the id of the item to be deleted
    {
        repo.deleteById(id);
    }

    public GroceryItem updateItem(Long id, GroceryItem updated){//method needs to know which item to be updated -the Id
        GroceryItem existing = getItemById(id); // Find
        existing.setName(updated.getName()); //Update
        existing.setCategory(updated.getCategory()); //Update
        existing.setQuantity(updated.getQuantity()); //Update
        return repo.save(existing); //Save.
    }

    public List<GroceryItem> getAllItems()
    {
        return repo.findAll();
    }

}
