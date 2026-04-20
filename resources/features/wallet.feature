Feature: Wallet Transfer

  Scenario: Successful transfer
    Given sender has sufficient balance
    And receiver exists
    When sender transfers 100 to receiver
    Then transfer should be successful

  Scenario: Insufficient balance
    Given sender has low balance
    And receiver exists
    When sender transfers 100 to receiver
    Then transfer should fail with insufficient balance

  Scenario: Sender not found
    Given sender does not exist
    When sender transfers 100 to receiver
    Then transfer should fail with sender not found

  Scenario: Receiver not found
    Given sender has sufficient balance
    And receiver does not exist
    When sender transfers 100 to receiver
    Then transfer should fail with receiver not found

  Scenario: Invalid amount
    Given sender has sufficient balance
    And receiver exists
    When sender transfers negative amount
    Then transfer should fail with invalid amount

  Scenario: Same user transfer
    Given sender and receiver are same
	When sender transfers to same user
	Then transfer should fail for same user