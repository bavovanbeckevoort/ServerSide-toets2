package be.thomasmore.bookserver.services;
import be.thomasmore.bookserver.model.Book;
import be.thomasmore.bookserver.model.Review;
import be.thomasmore.bookserver.model.User;
import be.thomasmore.bookserver.model.converters.ReviewDTOConvertor;
import be.thomasmore.bookserver.model.dto.ReviewDTO;
import be.thomasmore.bookserver.repositories.BookRepository;
import be.thomasmore.bookserver.repositories.ReviewRepository;
import be.thomasmore.bookserver.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ReviewDTOConvertor reviewDTOConverter;

    public ReviewDTO createReview(Integer bookId, ReviewDTO reviewDTO, String username) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        String.format("Book met id" + bookId + " niet gevonden.")));

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        String.format("user met gebruikers naam: " + username + " bestaat niet.")));

        List<Review> reviews = reviewRepository.findAll();
        for (Review review : reviews) {
            if (review.getUser().getUsername().equals(username) && review.getBook().equals(book)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "je hebt al een review voor dit boek ");
            }

        }
        Review reviewToSave = reviewDTOConverter.convertToEntity(reviewDTO);
        reviewToSave.setBook(book);
        reviewToSave.setUser(user);
        reviewToSave.setReviewerName(username);
        Review reviewToReturn = reviewRepository.save(reviewToSave);
        return reviewDTOConverter.convertToDto(reviewToReturn);

    }

    public List<ReviewDTO> getReviewsForBook(Integer bookId) {
        List<Review> reviews = reviewRepository.findAll();
        List<ReviewDTO> ReturnReviews = new ArrayList<>();
        for (Review review : reviews) {
            if(review.getBook().getId() == bookId) {
                ReturnReviews.add(reviewDTOConverter.convertToDto(review));
            }
        }

        return ReturnReviews;
    }
}
