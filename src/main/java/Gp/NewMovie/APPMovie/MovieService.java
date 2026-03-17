package Gp.NewMovie.APPMovie;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class MovieService {
    @Autowired
    private MovieRepository movieRepository;
    public List<Movie> findAll(){
        return movieRepository.findAll();

    }
    public Movie Create(Movie movie){
        return movieRepository.save(movie);
    }
 public void DeleteById(String  id ){
        if(movieRepository.existsById(id)){
            movieRepository.deleteById(id);
        }
        throw new RuntimeException(" you movie is deleted successfully :"+ id);
 }


}

