package Tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.ChatHistoryPage;

public class ChatHistoryDeleteTest extends BaseTest {
	
	
	@Test
	public void DeleteChatHistoryTest() {
		ChatHistoryPage searchCht=new ChatHistoryPage(driver);
		searchCht.Search();
		searchCht.DeleteChatHis();

		
	}

}
