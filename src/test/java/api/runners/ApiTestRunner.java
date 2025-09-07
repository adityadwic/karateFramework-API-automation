package api.runners;

import com.intuit.karate.junit5.Karate;

public class ApiTestRunner {
    
    @Karate.Test
    Karate testAll() {
        return Karate.run("classpath:api").tags("~@ignore");
    }
}
