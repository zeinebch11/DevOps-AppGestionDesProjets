package tn.esprit.backend;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Disabled("Nécessite une base MySQL, non disponible dans le pipeline Jenkins")
class BackendApplicationTests {

    @Test
    void contextLoads() {
    }

}
