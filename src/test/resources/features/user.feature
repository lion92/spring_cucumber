Feature: récupération utilisateur

  Scenario: récupérer un utilisateur existant
    Given un utilisateur avec id 1 existe
    When je demande son nom
    Then le nom retourné est "Alice"
