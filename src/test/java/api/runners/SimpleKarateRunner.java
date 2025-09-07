package test.java.api.runners;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;

public class SimpleKarateRunner {
    
    public static void main(String[] args) {
        System.out.println("🚀 Running Karate API Tests...");
        
        try {
            // Run smoke tests
            Results results = Runner.path("classpath:api")
                    .tags("@smoke")
                    .parallel(1);
            
            System.out.println("✅ Smoke Tests Results:");
            System.out.println("Features Total: " + results.getFeaturesTotal());
            System.out.println("Features Passed: " + results.getFeaturesPassed());
            System.out.println("Features Failed: " + results.getFeaturesFailed());
            System.out.println("Scenarios Total: " + results.getScenariosTotal());
            System.out.println("Scenarios Passed: " + results.getScenariosPassed());
            System.out.println("Scenarios Failed: " + results.getScenariosFailed());
            
            if (results.getFailCount() == 0) {
                System.out.println("🎉 All smoke tests passed!");
            } else {
                System.out.println("❌ Some tests failed!");
            }
            
            // Run all tests
            System.out.println("\n🔄 Running All API Tests...");
            Results allResults = Runner.path("classpath:api")
                    .tags("~@ignore")
                    .parallel(1);
            
            System.out.println("✅ All Tests Results:");
            System.out.println("Features Total: " + allResults.getFeaturesTotal());
            System.out.println("Features Passed: " + allResults.getFeaturesPassed());
            System.out.println("Features Failed: " + allResults.getFeaturesFailed());
            System.out.println("Scenarios Total: " + allResults.getScenariosTotal());
            System.out.println("Scenarios Passed: " + allResults.getScenariosPassed());
            System.out.println("Scenarios Failed: " + allResults.getScenariosFailed());
            
            if (allResults.getFailCount() == 0) {
                System.out.println("🎉 All tests passed! Karate Framework is working perfectly!");
            } else {
                System.out.println("❌ Some tests failed! Check the results above.");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error running tests: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
