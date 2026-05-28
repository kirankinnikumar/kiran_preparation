package selinium;

public class SampleLocat {
	
	

}



//Locators//

/*
Id:
driver.findelement(By.ID("submit.add-to-cart-announce")).click("fev");

Name:
driver.findelement(By.Name("submit.buy-now")).click("button");

linktext/partiallinktext:
driver.findelement(By.linktext("Visit the HARISSONS Store")).click("linktext");
driver.findelement(By.partiallinktext("HARISSONS Store")).click("partiallinktext");

classname:
int slider=driver.findelements(By.classname("a-carousel-card")).Size();
System.out.println(slider);

Tagname:
int links=driver.findelements(By.tagname("a")).Size();
System.out.println(links);
*/



//Css Selectors//

/*
Tag & id:
driver.findelement(By.cssselector(div#CardInstancebJGKnGHWk3uHNTw_Wk5G_w)).click("banner");

Tag & class:
driver.findelement(By.cssselector(div.a-cardui-header)).click("banner");

Tag & attribute:
driver.findelement(By.cssselector("div[id=CardInstancebJGKnGHWk3uHNTw_Wk5G_w]").click();	
	
Tag,calss & attribute:
driver.findelement(By.cssselector("div.a-cardui _fluid-quad-image-label-v2_style_fluidQuadImageLabel__3b-Iv[id=CardInstancebJGKnGHWk3uHNTw_Wk5G_w]").click();
	
*/



















	
	
	
	
	