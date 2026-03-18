Feature: search
@mobile @all
Scenario: Verify functionality of search textbox by providing product name and submit the data

Given launch an chrome browser
And Navigate to flipkart site
And click on cross icon of login option
When user provide "mobile" in search textbox
And user submit the data by click on search icon
Then validate user search product sucessfully by pageTitle is "Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com" 
And close chrome browser

@laptop @all
Scenario: Verify functionality of search textbox by providing product name and submit the data

Given launch an chrome browser
And Navigate to flipkart site
And click on cross icon of login option
When user provide "laptop" in search textbox
And user submit the data by click on search icon
Then validate user search product sucessfully by pageTitle is "Laptop- Buy Products Online at Best Price in India - All Categories | Flipkart.com" 
And close chrome browser