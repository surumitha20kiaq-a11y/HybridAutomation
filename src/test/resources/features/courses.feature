Feature: learner panel sign In 

Background:
Given user is on the Corzaar learner sign in page

Scenario: Verify learner sign In page
Then learner sign in page should be displayed 

Scenario Outline: verify OTP validation
    Given user is on the Corzaar learner sign in page
    When user enters mobile number "9080479635"
    And user enters name "Rahul Sharma"
    And user click sendone timepasscode button
    And user enter OTP in field "482913"
    And user click verify & enter learning space button
    Then learner successfully navigate to my learning space

Scenario: verify the public user access courses module 
When user click the courses module
Then user successfully navigate to the courses detailed page

Scenario: Verify default discipline dropdown value
    Then discipline dropdown should display "All"

Scenario Outline: Verify discipline dropdown values
    When user selects discipline "<discipline>"
    Then user should see relevant courses

Examples:
    | Technology |
    | Design     |
    |Marketing   |
Scenario Outline: Verify delivery format filter functionality
    Given user is on the Courses page
    When user selects delivery format "<deliveryFormat>"
    Then user should see courses matching the selected delivery format

Examples:
    | deliveryFormat        |
    | Live Online           |
    | In-Person / Classroom |
    | Hybrid                |
    | Self-Paced            |    
Scenario: Verify multiple delivery format selection
    Given user is on the Courses page
    When user selects "Live Online" delivery format
    And user selects "Hybrid" delivery format
    Then user should see courses matching the selected delivery formats
    
 Scenario: Verify free enrollment checkbox functionality
    Given user is on the Courses page
    When user selects the Free Enrollment Only checkbox
    Then user should see only free enrollment courses

 Scenario: Verify free enrollment checkbox deselection
    Given user is on the Courses page
    When user selects the Free Enrollment Only checkbox
    And user deselects the Free Enrollment Only checkbox
    Then user should see courses without the free enrollment filter
 Scenario Outline: Verify course sorting functionality
    Given user is on the Courses page
    When user selects "<sortValue>" from the sort dropdown
    Then courses should be sorted correctly by "<sortValue>"

Examples:
    | sortValue          |
    | Recommended        |
    | Highest rated      |
    | Course name        |
    | Duration           |
    | Price: Low to High |
    | Price: High to Low |
    | Newest Releases    |
    | Most Enrolled      |

