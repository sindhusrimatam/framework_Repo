package pac1;

import org.testng.annotations.Test;

public class ContactTest {
	@Test
	public void createContactTest() {
		System.out.println("Execute createContactTest");
		String URL=System.getProperty("url");
		String USERNAME=System.getProperty("usn");
		String PASSWORD=System.getProperty("psw");
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		
	}
	
	@Test
	public void modifyContactTest() {
		
		System.out.println("Execute modifyContactTest");
	}

}
