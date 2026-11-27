Feature: Flujo completo en OrangeHRM

  Scenario: login exitoso
    Given el usuario se encuentra en la pagina de login
    When el usuario ingresa credenciales "Admin" y "admin123"
    Then el usuario visualiza el dashboard

  Scenario: buscar empleado
    Given el usuario se encuentra en la pagina de login
    When el usuario ingresa credenciales "Admin" y "admin123"
    And el usuario navega a la seccion PIM
    And el usuario busca al empleado "john"
    Then el usuario visualiza los resultados de la busqueda

  Scenario: flujo completo E2E
    Given el usuario se encuentra en la pagina de login
    When el usuario ingresa credenciales "Admin" y "admin123"
    And el usuario navega a la seccion PIM
    And el usuario busca al empleado "john"
    And el usuario visualiza los resultados de la busqueda
    And el usuario cierra sesion
    Then el usuario visualiza la pagina de login

