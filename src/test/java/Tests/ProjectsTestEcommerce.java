package Tests;

import org.testng.Reporter;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.ProjectsPage;
import Pages.StartPage;

public class ProjectsTestEcommerce extends BaseTest {
	
	
	@Test
	public void EcommerceProject() throws InterruptedException {
	ProjectsPage Project= new ProjectsPage(driver);
	Project.EcommerceProjects();
	Thread.sleep(3000);
	
    StartPage start = new StartPage(driver);
    start.cookies();


	 String[] prompts = {
			 "Why does the users table include a role field?",
			    "How does the stock field in products affect order creation?",
			    "What is the relationship between orders and order_items?",
			    "Why is the status column in orders restricted to specific values?",
			    "How can you calculate the total revenue from the payments table?",
			    "What happens if a product is deleted but exists in order_items?",
			    "Why does the payments table require amount > 0?",
			    "How can you identify customers with no orders?",
			    "What happens if a user is deleted while orders exist?",
			    "Why is foreign key product_id used in order_items?",
			    "What is the purpose of having created_at in orders?",
			    "How do you find the top-selling product?",
			    "Why is email in users set as UNIQUE?",
			    "What indexing would help search products by name?",
			    "How can you list orders that have not been paid yet?",
			    "What SQL query lists the most frequent buyers?",
			    "Why is it useful to store both quantity and unit price in order_items?",
			    "How can you track failed or pending payments?",
			    "What happens if ON DELETE CASCADE is applied to orders?",
			    "Why normalize products and categories into separate tables?",
			    "How can you get the total number of orders per day?",
			    "Why is payment_method stored as VARCHAR instead of ENUM?",
			    "What query finds users who purchased a specific product?",
			    "Why are decimal types used for price instead of integers?",
			    "What is the purpose of the updated_at field in products?",
			    "How can you identify abandoned orders with no payments?",
			    "What data security measures are needed for payments table?",
			    "How would you extend schema to support product reviews?",
			    "What’s the difference between an order with one item vs. multiple items in this schema?",
			    "How can you enforce stock deduction only when payment succeeds?"
	        };

	        // Loop through all prompts in the same chat
	        for (int i = 0; i < prompts.length; i++) {
	            Reporter.log("Asking question " + (i + 1) + ": " + prompts[i], true);
	            start.sendPrompt(prompts[i]);     
	            Thread.sleep(7000);
	        }
	
	}
	

}
