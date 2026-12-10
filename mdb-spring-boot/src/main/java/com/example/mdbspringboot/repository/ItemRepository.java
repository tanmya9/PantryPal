package com.example.mdbspringboot.repository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.mdbspringboot.model.GroceryItem;

@Repository
public interface ItemRepository extends JpaRepository<GroceryItem, Long> {

	Optional<GroceryItem> findByName(String name);
	List<GroceryItem> findByCategory(String category);
	List<GroceryItem> findByNameContainingIgnoreCase(String keyword);

}
