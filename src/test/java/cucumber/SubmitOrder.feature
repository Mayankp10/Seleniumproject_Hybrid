@tag
Feature: Purchase the Order from ECommerce
         I want to use this feature filre
         
         
         Background:
         Given I landed on Ecommerce Page
         
         
         @tag2
         Scenario Outline: Positive Test of Purchasing the order
         Given Logged in with username<username> and Password <password>
         When I add product <Pname> to cart
         And CheckOut <Pname> and submit the order
         Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page
         
         Examples:
            
         |   username |  password | Pname |
         |   mynkp123@gmail.com |  Mynkp@123 | ZARA COAT 3 |

 