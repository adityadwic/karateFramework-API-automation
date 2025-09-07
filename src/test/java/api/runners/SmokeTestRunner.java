package api.runners;

import com.intuit.karate.junit5.Karate;

public class SmokeTestRunner {
    
    @Karate.Test
    Karate testSmoke() {
        return Karate.run("classpath:api").tags("@smoke");
    }
}
