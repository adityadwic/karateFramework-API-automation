import com.intuit.karate.Results;
import com.intuit.karate.Runner;

public class SimpleTestRunner {
    
    public static void main(String[] args) {
        // Run all feature files
        Results results = Runner.path("classpath:api").tags("~@ignore").parallel(1);
        
        System.out.println("Tests completed!");
        System.out.println("Total features: " + results.getFeaturesTotal());
        System.out.println("Passed: " + results.getFeaturesPassed());
        System.out.println("Failed: " + results.getFeaturesFailed());
        
        if (results.getFailCount() > 0) {
            System.exit(1);
        }
    }
}
