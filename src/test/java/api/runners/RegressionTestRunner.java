package api.runners;

import com.intuit.karate.junit5.Karate;

public class RegressionTestRunner {
    
    @Karate.Test
    Karate testRegression() {
        return Karate.run("classpath:api").tags("@regression");
    }
}
