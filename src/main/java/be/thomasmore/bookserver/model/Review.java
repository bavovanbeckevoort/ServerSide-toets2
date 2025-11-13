package be.thomasmore.bookserver.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity
public class Review {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;

    private int rating;
    @Size(max = 1000 , message = "review text cannot exceed 1000  characters")
    @Column(length = 1000 )
    private String reviewText;
    @Size(max = 100 , message = "reviewer name cannot exceed 100  characters")
    @Column(length = 100 )
    private String reviewerName;
    private LocalDateTime reviewDate;
    @ManyToOne
    private Book book;
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;
}
