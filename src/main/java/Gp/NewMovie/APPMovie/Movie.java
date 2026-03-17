package Gp.NewMovie.APPMovie;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection="movie")
public class Movie {
    private ObjectId type;
    private Long Roll;
    private String title;
    private String  ReleaseDate;
    private String Link;
}
