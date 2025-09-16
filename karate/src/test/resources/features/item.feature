Feature: Item controller
    Background:
      * def token = 'Bearer eyJhbGciOiJIUzI1NiJ9.eyJyb2xlIjoiQURNSU4iLCJpZCI6NTIsInN1YiI6InVzb3BzaGl5IiwiaWF0IjoxNzU4MDA5ODkwLCJleHAiOjE3NTgxNTM4OTB9.2fwa9naBQEqQKaukrARAVTzVvvaj1DuhjWXJxxBPbsc'

    Scenario: get all items
        Given url 'http://localhost:32810/items'
        And header Authorization = token
        When method GET
        Then status 200
        And match response != null

    Scenario: get all items unauthorized
        Given url 'http://localhost:32810/items'
        When method GET
        Then status 403

    Scenario: get specific item
        Given url 'http://localhost:32810/items/test_item'
        And header Authorization = token
        When method GET
        Then status 200
        And match response.name == 'test_item'

    Scenario: get specific item unauthorized
        Given url 'http://localhost:32810/items/test_item'
        When method GET
        Then status 403

    Scenario: update item
        Given url 'http://localhost:32810/items/update'
        And header Authorization = token
        And request { name: 'test_item', stored: '2' }
        When method POST
        Then status 200
        And match response.message == 'success'

    Scenario: update unauthorized
        Given url 'http://localhost:32810/items/update'
        And request { name: 'test_item', stored: '1' }
        When method POST
        Then status 403