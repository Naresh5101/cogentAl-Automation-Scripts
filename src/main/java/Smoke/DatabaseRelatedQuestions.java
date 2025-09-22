package Smoke;

import java.util.Arrays;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DatabaseRelatedQuestions {
	public static void main(String[] args) throws InterruptedException {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext br = browser.newContext();
		Page page = br.newPage();
		page.navigate("http://192.168.0.165:5001/");

		
		page.locator("//input[@name='email']").fill("bobwilson");
		page.locator("//input[@name='password']").fill("bobpass789");
		page.locator("//button[text()='Log in']").click();

		Locator content = page.locator("//div[text()='How can I help today ?']");
		if (content.textContent().equals("How can I help today ?")) {
			System.out.println("text matched >> Login sucessfully");
		} else {
			System.out.println("text doeset match");
		}
		page.locator("//button[text()='Accept All Cookies']").click();
		
		//Search something in the new chats
		//page.locator("//textarea[contains(@class,'w-full px-0')]").fill("")
		
		List<String> questions = Arrays.asList(
				"Write a SQL query to fetch all employees from the Employees table.",
				"Find the highest salary from the Employees table.",
				"Get the second highest salary from Employees.",
				"Retrieve employees who work in the 'IT' department.",
				"Find employees hired after 2020.",
				"Count the total number of employees in the company.",
				"List employees whose names start with 'A'.",
				"Get the average salary of employees in each department.",
				"Find employees who do not belong to any department.",
				"Write a query to display employee name and their manager’s name.",
				
				"Retrieve all departments from the Departments table.",
				"Find departments with more than 10 employees.",
				"Get department names along with total salary expense.",
				"Find departments where no employees are assigned.",
				"Write a query to list the department with the highest number of employees.",
				
				"List all customers from the Customers table.",
				"Find customers who have never placed an order.",
				"Retrieve the total number of orders placed by each customer.",
				"Find the top 5 customers based on order value.",
				"Write a query to display customers from 'New York'.",
				"Get all orders placed in the last 30 days.",
				"Find orders with a total amount greater than 5000.",
				"Retrieve the most expensive product ordered.",
				"Find customers who placed more than 3 orders in a month.",
				"Write a query to join Customers and Orders to display order details with customer names.",
				 
				"List all products from the Products table.",
				"Find the most expensive product in the Products table.",
				"Get products that are out of stock.",
				"Retrieve products supplied by supplier 'ABC Ltd'.",
				"Find the total stock value (price * quantity) of all products.",
				"List products where price is between 100 and 500.",
				"Find the top 3 products with the highest sales.",
				"Write a query to update the price of a product by 10%.",
				"Delete all products that are discontinued.",
				"Write a query to find duplicate product names in the Products table.",
				
				"Write a query to display employee name, department name using JOIN.",
				"Find all customers who ordered a product named 'Laptop'.",
				"Retrieve employee names along with their project names.",
				"Get order details with product name, customer name, and order date.",
				"Find employees who earn more than their manager.",
				"Write a query to fetch employees who joined in the same year.",
				"Retrieve departments where the average salary is greater than 50,000.",
				"Find customers who have placed orders in both 2022 and 2023.",
				"List employees who are not assigned to any project.",
				"Write a query to display the top 5 highest paid employees in each department."





			);

			// Locate the textarea element
			Locator askAnythingTextarea = page.locator("//textarea[contains(@class,'w-full px-0')]");

			// Loop through questions and input them into the textarea
			for (String question : questions) {
			    askAnythingTextarea.fill(question);
			    // Add any necessary delay or actions if needed, like clicking a submit button
			    // For example:
			     page.click("//button[@type='submit']");
			     Thread.sleep(1000); // optional, to wait before next input
			}
			
			
			
			page.locator("//div[contains(@class,'flex-1 overflow-hidden')]//ul//li").innerText();

	}

}
