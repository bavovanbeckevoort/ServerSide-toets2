package be.thomasmore.bookserver.repositories;

import be.thomasmore.bookserver.model.Author;
import be.thomasmore.bookserver.model.Book;
import be.thomasmore.bookserver.model.Review;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;

import java.util.Collection;
import java.util.List;
import java.util.Optional;


public interface ReviewRepository extends CrudRepository<Review, Integer> {
    @NonNull
    List<Review> findAll();


}