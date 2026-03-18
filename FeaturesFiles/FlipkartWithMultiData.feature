Feature: search

@multi @smoke @regression
Scenario Outline:

Given launch an chrome browser
And Navigate to flipkart site
And click on cross icon of login option
When user provide <search> in search textbox
And user submit the data by click on search icon
Then validate user search product sucessfully by pageTitle is <expected_title>
And close chrome browser

Examples:

         |search        |  expected_title  |
         |"Mobile"      | "Mobile- Buy Products Online at Best Price in India - All Categories \| Flipkart.com" |
         |"Laptop"      | "Laptop- Buy Products Online at Best Price in India - All Categories \| Flipkart.com" |
         |"Ac"          | "Ac- Buy Products Online at Best Price in India - All Categories \| Flipkart.com" |
         |"Tv"          | "Tv- Buy Products Online at Best Price in India - All Categories \| Flipkart.com" |