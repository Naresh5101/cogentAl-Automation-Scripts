package Smoke;

import java.util.Arrays;
import java.util.List;
import com.microsoft.playwright.*;

public class CompareCogentClaude {
    public static void main(String[] args) throws InterruptedException {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext context = browser.newContext();

        // --------- LOGIN COGENTAI ----------
        Page cogentPage = context.newPage();
        cogentPage.navigate("http://192.168.0.165:5001/");
        cogentPage.locator("//button[text()='Accept All Cookies']").click();
        cogentPage.locator("//input[@name='email']").fill("bobwilson");
        cogentPage.locator("//input[@name='password']").fill("bobpass789");
        cogentPage.locator("//button[text()='Log in']").click();
        System.out.println("✅ Logged into CogentAI");

        // --------- QUESTIONS ----------
        List<String> questions = Arrays.asList(
            "What is the capital of France?",
            "How does photosynthesis work?",
            "Tell me a fun fact about space?",
            "What are the benefits of learning a new language?",
            "How do you make a perfect cup of coffee?"
        );

        Locator cogentBox = cogentPage.locator("//textarea[contains(@class,'w-full px-0')]");

        for (String question : questions) {
            System.out.println("\n🔹 Question: " + question);

            // ---------- ASK COGENT ----------
            cogentBox.fill(question);
            cogentPage.click("//button[@type='submit']");

            // Wait for last response paragraph
            cogentPage.waitForSelector(
                "xpath=(//div[contains(@class,'message')])[last()]//p[contains(@class,'leading-relaxed')]",
                new Page.WaitForSelectorOptions().setTimeout(30000L)
            );

            // Capture Cogent response
            String cogentResp = cogentPage
                .locator("xpath=(//div[contains(@class,'message')])[last()]//p[contains(@class,'leading-relaxed')]")
                .innerText();

            System.out.println("Cogent response => " + cogentResp);

            Thread.sleep(2000); // small delay before next question
        }

        browser.close();
        playwright.close();
    }
}