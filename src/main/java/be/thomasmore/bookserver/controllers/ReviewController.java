package be.thomasmore.bookserver.controllers;


import be.thomasmore.bookserver.model.dto.BookDetailedDTO;
import be.thomasmore.bookserver.model.dto.ReviewDTO;
import be.thomasmore.bookserver.services.BookService;
import be.thomasmore.bookserver.services.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
@Slf4j
public class ReviewController {


    @Autowired
    private ReviewService reviewService;


    @Operation(summary = "create a new review in the database.",
            description = "The requestBody needs to be valid . </br>" +
                    "</br>" +
                    "a bookId is needed </br>" +
                    "</br>" +
                    "Returns new review (containing id from database). ")
    @PostMapping("/books{bookId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewDTO createReview(@PathVariable Integer bookId,
                                  @RequestBody @Valid ReviewDTO dto,
                                  Principal principal) {

        return reviewService.createReview(bookId, dto, principal.getName());
    }

    @Operation(summary = "returns list of reviews from the database. for a bookId",
            description =
                    "returns list of reviews from the database. for a bookId ")

    @GetMapping("/books/{bookId}/reviews")
    public List<ReviewDTO> getReviewsForBook(@PathVariable Integer bookId) {
        return reviewService.getReviewsForBook(bookId);

    }
}
