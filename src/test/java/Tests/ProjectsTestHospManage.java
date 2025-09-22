package Tests;

import org.testng.Reporter;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.ProjectsPage;
import Pages.StartPage;

public class ProjectsTestHospManage extends BaseTest {
	
	
	@Test
	public void HospitalManagementProject() throws InterruptedException {
	ProjectsPage Project= new ProjectsPage(driver);
	Project.HosMangeProjects();
	Thread.sleep(3000);
	
    StartPage start = new StartPage(driver);
    start.cookies();


	 String[] prompts = {
			 "Why is phone in the patients table set as UNIQUE?",
			    "How do appointments link patients and doctors?",
			    "What is the purpose of the medical_records table?",
			    "Why is billing.amount restricted with CHECK (amount >= 0)?",
			    "How can you fetch all appointments for a specific doctor?",
			    "What happens to appointments if a patient record is deleted?",
			    "How does the schema ensure tracking of patient medical history?",
			    "What is the role of the primary key in each table of this system?",
			    "Why do appointments include both date and time columns?",
			    "How can you identify patients who have never booked an appointment?",
			    "What is the purpose of setting DEFAULT CURRENT_DATE for join_date in patients?",
			    "How can you track unpaid bills from the billing table?",
			    "Why does the medical_records table reference both patients and doctors?",
			    "What happens if a doctor is deleted while linked medical_records exist?",
			    "How would you generate a report of total billing amounts per patient?",
			    "Why is it important to store diagnosis and treatment in medical_records?",
			    "How can you find doctors with no appointments scheduled?",
			    "What is the benefit of using foreign keys in this schema?",
			    "How does the schema handle one-to-many relationships between doctors and appointments?",
			    "Why is normalization important in the hospital database?",
			    "What potential issues arise if phone was not set as UNIQUE in patients?",
			    "How can you retrieve a patient’s complete history including appointments, medical_records, and billing?",
			    "What SQL query would you write to find overdue bills?",
			    "Why is data integrity critical in a hospital management system?",
			    "What are the cascading effects if ON DELETE CASCADE was added to appointments?",
			    "How can you design a query to show the busiest doctor based on appointment count?",
			    "What security measures should be taken when handling patient data?",
			    "Why might indexing be useful on appointment_date in the appointments table?",
			    "How can the schema be extended to support hospital departments or wards?"
	        };

	        // Loop through all prompts in the same chat
	        for (int i = 0; i < prompts.length; i++) {
	            Reporter.log("Asking question " + (i + 1) + ": " + prompts[i], true);
	            start.sendPrompt(prompts[i]);     
	            Thread.sleep(7000);
	        }
	
	}
	

}