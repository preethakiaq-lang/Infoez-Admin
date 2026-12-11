Feature: Infoez Admin Module functionality

Scenario Outline:Dashboard page loaded
Given  user is on infoez dashboadpage
When  user clicks Signin on the top cornor
And  user  enters Email id in the Emailfield    "<Emailid>"
And  user enters  password in the passwordfield "<password>"
And user clicks signin button
Then User should be navigated to the Adminpage "<result>"

Examples:
| Emailid  | password  |  result |
| admin@infoez.com  | Admin@123  |  Valid |


Scenario: Top Navigation Menu check functionality
When  user wait for invisibility of welcome message
When user clicks Explore button on top menu
Then users validates Explore page  is opened
And user clicks Nearme button on top menu
Then users validates Nearme map view page  is opened
And user clicks Howitworks button on top menu
Then user validates Howitworks page details 
And user clicks Howitworks button on top menu
Then user validates Howitworks page details 
And user clicks pricing button on top menu
Then user navigates to merchant subscription page


Scenario: Verify Admin page Functionality
When  user wait for invisibility of welcome message
When user clicks home page profile menu 
And user clicks Admin on profile
Then user validates Admin page opened

Scenario:Side navigation menu list
When  user clicks overview on the side navigation menu
And user verifies overview page is loaded correctly
Then  user verifies overview summary cards displayed
And User clicks pending on the side navigation menu
And user validates pending page opened


Scenario Outline: Verify pending module page functionality
When user clicks  approve businesses request
And user validates pending request has approved message appeared
And user clicks Reject businesses request
And user validates Reject popup window opened
And user clicks cancel reject popup 
And user clicks Reject businesses request
And user Enter Reason for reject request "<Reason>"
And user clicks the reject button in popup
Then user validates Reject buisnesses reject message has appeared

Examples:

|Reason|
|Does not meet our guidelines     |


Scenario:Users module page fuctionality
Given  user clicks users on the side navigation menu
Then  user validates users page opened
When  user clicks Role from dropdwon
And user deletes one user from list
And user cancel the delete popmenu
And user deletes one user from list
And user confirm the delete option from popup


Scenario:Businesses module page functionality
And users clicks Businesses on the side navigation menu
And user validates Businesses page opened
And  user clicks featured in businesses
Then   user  validates the businesses as featured
And  user clicks unfeatured in businesses
Then  user  validates the businesses as unfeatured


Scenario:Businesses module page delete business functionality
And user deletes one business from list 
And user cancel the delete popmenu businesss
And user deletes one business from list 
Then  user confirm the delete option from popup  businesss

Scenario:Claim page functionality check
And users clicks claims on the side navigation menu
And user validates claims page opened
#When users clicks approve on claims page
#Then user validates approve as changed to approved
#When user clicks Reject on claims page
#Then user validates Reject as changed to rejected

Scenario Outline:Categories page functionality check
When users clicks categories on the side navigation menu
And user  validates categories page is opened 
When user enters new cagtegory in searchbox "<Newcategory>"
Then user validates new category added toast message appear
And user clicks delete icon in one category
Then user validates deleted cagtegory toast message appear

Examples:
|Newcategory|
|health   | 


Scenario: Verify Profile page on Admin module
When user clicks Admin profile menu
And user verifies admin profile menu opened
And user clicks Profile on menu
Then user validates Profile page opened

Scenario Outline:Profile page details updation
Given  user Enters  Name in profileNamefield "<Name>"
When  user Enters the PhoneNumber in PhoneNumberfield  "<Phone>"
And  user Enters the Avatar URL  "<AvatarURL>"
Then user validate the profile details updated successfully "<status>"

Examples:
| Name | Phone | AvatarURL|result |
|Admin |8765432112|https://d1scrlu46in5th.cloudfront.net|valid|


Scenario: Verify Favorites page
When user clicks profile menu
And user clicks Favorites on profile
Then user validates Favorites page opened

Scenario: Verify My Reviews page
When user clicks profile menu
And user clicks My Reviews on profile
Then user validates My Reviews page opened

Scenario: Verify My Enquiries page
When user clicks profile menu
And user clicks My Enquiries on profile
Then user validates My Enquiries page opened

Scenario: Verify Notifications page
When user clicks profile menu
And user clicks Notifications on profile
Then user validates Notifications page opened
And user clicks notification Mark as read button
And user clicks notification mark all as read


Scenario: Verify Subscription page
When user clicks profile menu
And user clicks Subscription on profile
When  user navigates to  subscription page


Scenario: Verify Business Dashboard page
When user clicks profile menu
And user clicks Business Dashboard on profile
Then user validates Business Dashboard page opened


Scenario: verify footor navigation menu
Given user clicks All Businesses in bottom
Then user validates  All Businesses page opened
When user clicks featured in bottom
Then user validates  featured page opened
When user clicks toprated in bottom
Then user validates  toprated page opened
When user clicks  add your businesses
And user clicks pricing plans
Then user validates  pricing plans page opened
And user clicks how claims work
Then user validates how claims work page opened
And user clicks  pricing in bottom
Then user validates  pricing in bottom page opened
And user clicks Contact in bottom
# Then  user validates  Contact in bottom page opened


Scenario: Verify Logout
When user clicks profile menu 
And user clicks Log out on profile
Then user validates Login page opened



