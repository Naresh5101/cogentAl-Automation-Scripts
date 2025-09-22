package Tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.ChatHistoryPage;

public class ChatHistoryTest extends BaseTest{
	
	
	@Test
	public void ChatSrachHistoryTest() {
		ChatHistoryPage searchCht=new ChatHistoryPage(driver);
		searchCht.Search();
		searchCht.ChatHistory();
		
		
	}

}
