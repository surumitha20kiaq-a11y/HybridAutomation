Feature: learner panel sign In 

Background:
Given user is on the Corzaar learner sign in page

Scenario: Verify learner sign In page
Then learner sign in page should be displayed 

Scenario Outline: verify mobile number validation
When user enter mobile numbers "<MobileNumber>"
And user clicks the one time passcode button
Then user should see mobile validation "<ExpectedResult>"

Examples:
|MobileNumber             |ExpectedResult|
|98765432                 |valid         |
|123456789                | valid        |
|123456789012345          | valid        |
|123456                   | Invalid      |
|ABCDRESZCHUI             | Invalid      |
|!@#$%^&                  | Invalid      |

Scenario Outline: verify name field validation 
When user enters valid mobilenumber "<MobileNumber>"
And User clicks onetime passcode button
And user enter name "<Name>"
Then User should see name validation "<Expectedresult>"

Examples:
|MobileNumber        | Name       | ExpectedResult   |
|9876543210          |priya       |  valid           |
|9876543210          |123456      |  Invalid         |
|9876543210          |!@#$%       |  Invalid         |
|9080479635          |            |  valid           |


