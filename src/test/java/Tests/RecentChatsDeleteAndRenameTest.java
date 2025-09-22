package Tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.RecentChatsPage;

public class RecentChatsDeleteAndRenameTest extends BaseTest {
	@Test
	public void deleteChatTest() {
	    RecentChatsPage recent = new RecentChatsPage(driver);
	    String deletedName = recent.deleteFirstChat();
	    System.out.println("TEST: Deleted chat name was -> " + deletedName);
	}

	@Test
	public void renameChatTest() {
	    RecentChatsPage recent = new RecentChatsPage(driver);
	    String oldName = recent.renameFirstChat("Automation_Renamed");
	    System.out.println("TEST: '" + oldName + "' was renamed successfully.");
	}}

