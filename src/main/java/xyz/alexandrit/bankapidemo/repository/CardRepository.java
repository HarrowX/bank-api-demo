package xyz.alexandrit.bankapidemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.alexandrit.bankapidemo.entity.Card;

public interface CardRepository extends JpaRepository<Card, String> {

}
