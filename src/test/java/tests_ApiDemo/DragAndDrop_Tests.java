package tests_ApiDemo;

import org.testng.Assert;
import org.testng.annotations.Test;

import apiDemoPages.DragAndDropPage;
import apiDemoPages.MainMenuPage;
import apiDemoPages.ViewsPage;
import base.BaseTest;

public class DragAndDrop_Tests extends BaseTest{

	@Test
	public void dragAndDrop_Product() {
		MainMenuPage mainMenuPage = new MainMenuPage(driver);
		mainMenuPage.openMenuItem("Views");
		
		ViewsPage viewsPage = new ViewsPage(driver);
		viewsPage.openViewsItem("Drag and Drop");
		
		DragAndDropPage dragAndDropPage = new DragAndDropPage(driver);
		dragAndDropPage.dragAndDrop("drag_dot_1", 649, 612);
		
		Assert.assertEquals(dragAndDropPage.getDragAndDropResult(), "Dropped!");
	}
	
}
