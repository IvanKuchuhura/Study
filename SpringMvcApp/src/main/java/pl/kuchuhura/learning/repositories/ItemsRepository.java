package pl.kuchuhura.learning.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.kuchuhura.learning.models.Item;
import pl.kuchuhura.learning.models.Person;

import java.util.List;

@Repository
public interface ItemsRepository extends JpaRepository<Item,Integer> {
    List<Item> findByOwner(Person owner);

    List<Item> findByItemName(String itemName);

    
}
