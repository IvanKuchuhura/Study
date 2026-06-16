package pl.kuchuhura.Project2Boot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.kuchuhura.Project2Boot.models.Person;

public interface PersonRepository extends JpaRepository<Person,Integer> {
}
