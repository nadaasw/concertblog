package hello.concertblog;

import jakarta.persistence.EntityListeners;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EntityListeners(EntityListeners.class)
public class ConcertblogApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConcertblogApplication.class, args);
    }

}
