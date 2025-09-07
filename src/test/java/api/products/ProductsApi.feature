Feature: Products API Tests
  
  Background:
    * url baseUrl
    
  @products @smoke
  Scenario: Get all products list - Success
    Given path 'productsList'
    When method GET
    Then status 200
    And match response.responseCode == 200
    And match response.products == '#present'
    And match response.products == '#array'
    
  @products @regression  
  Scenario: Verify products list structure
    Given path 'productsList'
    When method GET
    Then status 200
    And match response.responseCode == 200
    And match response.products == '#array'
    And match response.products[0].id == '#number'
    And match response.products[0].name == '#string'
    
  @products @negative
  Scenario: Verify invalid endpoint returns proper error
    Given path 'invalidProductsList'
    When method GET
    Then status 404
    And match responseStatus == 404
