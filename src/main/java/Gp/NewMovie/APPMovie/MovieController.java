package Gp.NewMovie.APPMovie;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("AllMovie")
public class MovieController {
    @Autowired
    private MovieService movieService;
    @GetMapping("/All")
    public ResponseEntity<List<Movie>> getMovie(){
        return new ResponseEntity<>(movieService.findAll(), HttpStatus.OK) ;
    }


    @PostMapping("/movie")
   public ResponseEntity<Movie> AddMovie(@RequestBody Movie movies){
        Movie  addMovie=movieService.Create(movies);
        return new ResponseEntity<>(addMovie,HttpStatus.CREATED);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String>  deleteMovie(@PathVariable  String id){
        movieService.DeleteById(id);
        return new ResponseEntity<>("you deleted movie successfully" + id,HttpStatus.OK);
    }

}
