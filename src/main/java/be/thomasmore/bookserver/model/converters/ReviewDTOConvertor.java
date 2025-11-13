package be.thomasmore.bookserver.model.converters;

import be.thomasmore.bookserver.model.Review;
import be.thomasmore.bookserver.model.dto.ReviewDTO;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ReviewDTOConvertor {


    @Autowired
    private ModelMapper modelMapper;

    /**
     * @param review the entity from the db
     * @return AuthorDTO object to send to the client.
     */
    public ReviewDTO convertToDto(Review review) {
        return modelMapper.map(review, ReviewDTO.class);
    }

    /**
     *
     * @param reviewDto for the client
     * @return   Review object to send to the DB
     */
    public Review convertToEntity(ReviewDTO reviewDto) {
        return modelMapper.map(reviewDto, Review.class);
    }
}


