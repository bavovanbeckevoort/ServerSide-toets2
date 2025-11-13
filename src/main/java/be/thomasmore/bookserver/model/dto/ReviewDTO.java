package be.thomasmore.bookserver.model.dto;
import be.thomasmore.bookserver.model.Book;
import be.thomasmore.bookserver.model.User;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
public class ReviewDTO {
    private int id;
    private int rating;
    private String reviewText;
    private String reviewerName;
    private LocalDateTime reviewDate;
    private Book book;
    private User user;

}
