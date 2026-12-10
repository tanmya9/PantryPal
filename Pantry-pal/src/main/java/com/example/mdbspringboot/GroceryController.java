package com.example.mdbspringboot;

import com.example.mdbspringboot.model.GroceryItem;
import com.example.mdbspringboot.service.GroceryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
public class GroceryController {

    @Autowired
    private GroceryService service;

    @GetMapping("/items")
    public List<GroceryItem> getAllItems() //Return a list of all the items
    {
        return service.getAllItems();
    }

    @PostMapping("item")
    public GroceryItem addItem(@RequestBody GroceryItem item) //RequestBody contains the item which the user adds
    {
        return service.addItem(item);
    }

    @GetMapping("item/{id}")
    public GroceryItem getItemById(@PathVariable Long id)
    {
        return service.getItemById(id);
    }

    @PutMapping("/{id}")
    public GroceryItem updateItemById(@PathVariable Long id, @RequestBody GroceryItem item) //PathVariable to catch the id and requestbody to pass the updated item
    {
        return service.updateItem(id, item);
    }

    @GetMapping("/search")
    public List<GroceryItem> searchItems(@RequestParam String keyword){
        return service.searchItems(keyword);
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id)
    {
        service.deleteItem(id);
    }

    @GetMapping("/category/{category}")
    public List<GroceryItem> getItemsByCategory(@PathVariable String category){
        return service.getItemsByCategory(category);
    }

}
