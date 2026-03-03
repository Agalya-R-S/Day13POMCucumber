Feature: Place Order

Background: User Login
Given User is on login page
When User enters "standard_user" and "secret_sauce"
Then User should be on Home Page

Scenario: Add Item to Cart
Given User should be on Home Page
When User add item to cart
Then Item must be added

Scenario: Delete an Item
Given Cart must have items
When User delete an item
Then Should delete item from cart

Scenario: Checkout Order
Given User is on Cart Page
When User do checkout
Then Should navigate to Checkout page