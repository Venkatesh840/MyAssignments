package week1.day2;

public class Browser {
	
	void launchBrowser(String browserName)
	{
		System.out.println(browserName);
	}
	
	String loadUrl()
	{
		return "Url loaded successfully";
	}

	public static void main(String[] args) {
		Browser name= new Browser();
		name.launchBrowser("firefox is launched");
		System.out.println(name.loadUrl());	

	}

}
