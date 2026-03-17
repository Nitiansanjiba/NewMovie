package Gp.NewMovie.Management;

import com.mongodb.MongoCredential;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.lang.module.ModuleFinder;

public interface ManageRepo extends MongoRepository<Management,String> {
}
