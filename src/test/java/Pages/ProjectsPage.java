package Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectsPage {
	WebDriver driver;

	@FindBy(xpath = "//span[text()='Projects']")
	WebElement ProjectsBtn;

	// Projects
	@FindBy(xpath = "//h3[text()=\"Library Management System\"]")
	WebElement LibraryPro;
	@FindBy(xpath = "//h3[text()='E‑Commerce Shop Database']")
	WebElement ecommercePro;
	@FindBy(xpath = "//h3[text()='Hospital Patient Management']")
	WebElement HospitalManagementPro;

	

	public ProjectsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void LibraryProjects() {
		ProjectsBtn.click();
		LibraryPro.click();
		// StartPage start = new StartPage(driver)
	}

	public void EcommerceProjects() {
		ProjectsBtn.click();
		ecommercePro.click();
	}

	public void HosMangeProjects() {
		ProjectsBtn.click();
		HospitalManagementPro.click();
	}

	

}
