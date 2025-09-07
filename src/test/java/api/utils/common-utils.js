function commonUtils() {
  // Simple utility functions for Karate tests
  return {
    // Basic response validation
    validateResponse: function(response, expectedStatus) {
      karate.match(response, '#object');
      if (expectedStatus) {
        karate.match(responseStatus, expectedStatus);
      }
    },
    
    // Get current timestamp
    getCurrentTimestamp: function() {
      return new Date().getTime();
    },
    
    // Simple logging
    log: function(message) {
      karate.log(message);
    }
  };
}
