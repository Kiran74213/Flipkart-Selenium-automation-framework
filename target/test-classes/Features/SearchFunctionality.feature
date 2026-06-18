Feature: To validate the Filpkart application

Background:

Given Launch the Flipkart Application
When Close the popup
Then It should Navigate to the Home Page

Scenario: To validate the Search Functionality

Given Text enter in the Search Field
When Click the Search button
Then It should navigate the search result page and display the relavent details
#Then Extract the result and print in the console
#Then Print the third result in the console
And Select the Brand
And Select the Ram
And Select the Price range
And Select the Batery Capacity
Then It should display the Relevent result
