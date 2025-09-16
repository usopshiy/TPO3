Feature: Auth Controller
    Scenario: Successful login
        Given url 'http://localhost:32810/auth/sign-in'
        And request { username: 'usopshiy1', password: 'testtes'}
        When method POST
        Then status 200
        And match response.token != null

    Scenario: Wrong password login
        Given url 'http://localhost:32810/auth/sign-in'
        And request { username: 'usopshiy1', password: 'test' }
        When method POST
        Then status 400
        And match response.message == 'Bad credentials'

    Scenario: Login non existing user
        Given url 'http://localhost:32810/auth/sign-in'
        And request { username: 'usopshiy2', password: 'testtes' }
        When method POST
        Then status 400
        And match response.message == 'User not found'

    Scenario: Sign up existing user
        Given url 'http://localhost:32810/auth/sign-up'
        And request { username: 'usopshiy1', password: 'test' }
        When method POST
        Then status 400
        And match response.message == 'User with such username already exists'