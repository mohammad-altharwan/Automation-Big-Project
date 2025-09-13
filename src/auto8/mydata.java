package auto8;

import java.util.Random;

public class mydata {
	Random ran = new Random();
	
	String [] FirstName= {"mohammad","awad","ali","ahmad"};
	String [] LastName= {"mahmoud","ammar","omar","qosui"};
	String Domain = "@gmail.com";
	int RandomNumberEmail= ran.nextInt(999);
	String Telephone="+962790798716"; 
	String Fax="1234";
	String Adress_1="Amman-Jordan";
	
	int FirstNameIndex =ran.nextInt(FirstName.length);
	int LastNameIndex = ran.nextInt(LastName.length);
	
	
	String TheFirstName =FirstName[FirstNameIndex];
	String TheLastName =LastName[LastNameIndex];
	String Email = TheFirstName+TheLastName+RandomNumberEmail+Domain;
	int SelectStateRandom=ran.nextInt(1,12);
	 String zip="1777";
	 
	 String LoginName= TheFirstName + TheLastName + RandomNumberEmail;
	 String Password= "moha$$#";
	 
	 String ExpectiedResult="YOUR ACCOUNT HAS BEEN CREATED!";
	 String Expectiedlogout="ACCOUNT LOGOUT";
	 //
	 String ExpectLogoutMessage="You have been logged off ";

}
