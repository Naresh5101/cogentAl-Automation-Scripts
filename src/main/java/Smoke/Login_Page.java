package Smoke;

import java.util.Arrays;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Login_Page {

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
				
			    "What is the capital of France?",
			    "How does photosynthesis work?",
			    "Can you tell me a fun fact about space?",
			    "What are the benefits of learning a new language?",
			    "How do you make a perfect cup of coffee?",
			    "What is the tallest mountain in the world?",
			    "How does the internet impact daily life?",
			    "What are some tips for staying healthy?",
			    "Can you explain the theory of relativity?",
			    "What's the best way to learn programming?",
			    "What is the capital of Japan?",
			    "Who wrote the play Romeo and Juliet?",
			    "Which planet is closest to the Sun?",
			    "How many continents are there in the world?",
			    "What is the national animal of India?",
			    "Which is the longest river in the world?",
			    "What is the largest desert on Earth?",
			    "Who painted the Mona Lisa?",
			    "What is the boiling point of water in Celsius?",
			    "Which language has the most native speakers?",

			    // Science
			    "What is the chemical symbol for gold?",
			    "Who developed the theory of evolution?",
			    "What is the hardest natural substance on Earth?",
			    "What is the speed of light in vacuum?",
			    "Which gas is most abundant in the Earth's atmosphere?",
			    "What organ in the human body pumps blood?",
			    "What is the process by which plants make food?",
			    "Which vitamin is produced when sunlight hits the skin?",
			    "What is the smallest unit of life?",
			    "Who discovered penicillin?",

			    // Technology
			    "Who is known as the father of computers?",
			    "What does HTTP stand for?",
			    "Which company developed the iPhone?",
			    "What is artificial intelligence?",
			    "What does CPU stand for?",
			    "What is the function of RAM in a computer?",
			    "Who founded Microsoft?",
			    "What is blockchain technology?",
			    "What is cloud computing?",
			    "What programming language is used for Android development?",

			    // History
			    "Who was the first President of the United States?",
			    "In which year did World War II end?",
			    "Who discovered America?",
			    "Which empire built the Colosseum in Rome?",
			    "Who was Cleopatra?",
			    "Which country was formerly known as Persia?",
			    "Who was the first man to walk on the Moon?",
			    "When did India gain independence?",
			    "What was the Cold War?",
			    "Who was the last Mughal emperor of India?",

			    // Geography
			    "Which country has the largest population?",
			    "What is the capital of Australia?",
			    "Which ocean is the largest?",
			    "What is the currency of Japan?",
			    "Which mountain range includes Mount Everest?",
			    "What is the capital of Brazil?",
			    "Which country is called the Land of the Rising Sun?",
			    "Which continent is the Sahara Desert in?",
			    "What is the capital of South Africa?",
			    "Which river flows through Egypt?",

			    // Health & Lifestyle
			    "How many bones are in the human body?",
			    "What is the normal human body temperature?",
			    "What are carbohydrates?",
			    "What is the function of red blood cells?",
			    "How many chambers does the human heart have?",
			    "What are probiotics?",
			    "What are the benefits of drinking water?",
			    "What causes diabetes?",
			    "How many hours of sleep do adults need?",
			    "What is meditation?",

			    // Fun & Random
			    "What is the fastest land animal?",
			    "Which animal is known as the ship of the desert?",
			    "What is the most popular sport in the world?",
			    "Who is the author of Harry Potter?",
			    "Which country invented pizza?",
			    "What is the tallest building in the world?",
			    "What is the national sport of Canada?",
			    "Which bird can mimic human speech?",
			    "What is the most spoken language in the world?",
			    "What is the most consumed beverage after water?",

			    // Add many more in same style (covering 200)
			    "What is the capital of Canada?",
			    "What is the currency of the UK?",
			    "What is the largest planet in our solar system?",
			    "Who is known as the father of physics?",
			    "What is the chemical symbol for water?",
			    "Which is the smallest country in the world?",
			    "What is the freezing point of water?",
			    "Who wrote The Odyssey?",
			    "What is the study of fossils called?",
			    "Which gas do humans exhale during respiration?"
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
