package Tests;

import org.testng.Reporter;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.ProjectsPage;
import Pages.StartPage;

public class ProjectsTestLibrary extends BaseTest {
	
	
	@Test
	public void LibraryProject() throws InterruptedException {
	ProjectsPage Project= new ProjectsPage(driver);
	Project.LibraryProjects();
	Thread.sleep(3000);
	
    StartPage start = new StartPage(driver);
    start.cookies();


	 String[] prompts = {
			 "Why is email in the members table marked as UNIQUE?",
			    "What does the available field in the books table represent?",
			    "Explain the purpose of the due_date column in the loans table.",
			    "Why is penalties.amount constrained with CHECK (amount >= 0)?",
			    "How can you find all overdue loans?",
			    "What happens if an author is deleted but their books still exist?",
			    "Why is a foreign key used in books for author_id?",
			    "How do penalties link to specific loans?",
			    "What happens if a loan is deleted while penalties exist?",
			    "How can you find members with multiple overdue books?",
			    "Why is join_date in members set to DEFAULT CURRENT_DATE?",
			    "How does the schema prevent duplicate members?",
			    "What is the purpose of return_date in the loans table?",
			    "How would you generate a report of the most borrowed books?",
			    "What happens if a book is deleted but loans exist for it?",
			    "Why is book availability marked as a BOOLEAN instead of a number?",
			    "How can you calculate total penalties collected?",
			    "What SQL query would list all books by a specific author?",
			    "Why is it important to normalize author and book details?",
			    "What does ON DELETE behavior mean in this schema?",
			    "How can you find members who have never borrowed a book?",
			    "Why is primary key SERIAL used instead of natural keys?",
			    "How does the schema support tracking of book availability?",
			    "What are the cascading effects if ON DELETE CASCADE is added in loans?",
			    "How would you list the most active members in the library?",
			    "What indexing could improve loan search by due_date?",
			    "How do you ensure a book cannot be loaned twice at the same time?",
			    "How can the schema be extended to handle multiple copies of the same book?",
			    "What measures should be taken to secure member data?",
			    "Why is it important to store penalty status instead of just amount?"
	        };

	        // Loop through all prompts in the same chat
	        for (int i = 0; i < prompts.length; i++) {
	            Reporter.log("Asking question " + (i + 1) + ": " + prompts[i], true);
	            start.sendPrompt(prompts[i]);     
	            Thread.sleep(7000);
	        }
	
	}
	

}
