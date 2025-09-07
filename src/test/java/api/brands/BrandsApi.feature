Feature: Brands API Tests
  
  Background:
    * url baseUrl
    
  @brands @smoke
  Scenario: Get all brands list - Success
    Given path 'brandsList'
    When method GET
    Then status 200
    And match response.responseCode == 200
    And match response.brands == '#present'
    And match response.brands == '#array'
    
  @brands @regression
  Scenario: Verify brands list structure
    Given path 'brandsList'
    When method GET
    Then status 200
    And match response.responseCode == 200
    And match response.brands == '#array'
    And match response.brands[0].id == '#number'
    And match response.brands[0].brand == '#string'
    
  @brands @negative
  Scenario: Verify invalid endpoint returns proper error
    Given path 'invalidBrandsList'
    When method GET
    Then status 404
    And match responseStatus == 404
