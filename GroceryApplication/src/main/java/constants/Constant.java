package constants;
//this constant class is used for  values which is not changes during execution
public class Constant {
	public static final String CONFIGFILE=System.getProperty("user.dir")+ "/src/main/resources/config.property";
	public static final String TESTDATA=System.getProperty("user.dir")+ "/src/main/resources/TestData.xlsx";
	public static final String VALIDCREDENTIALERROR=System.getProperty("user was unable to login with valid credentials");
	public static final String INVALIDCREDENTIALERROR=System.getProperty("user is able to login with invalid credentials");
	public static final String LOGOUTERROR=System.getProperty("user is unable to logout");
	public static final String ADDUSERERROR=System.getProperty("user is unable to create new admin user");
	public static final String SEARCHERROR=System.getProperty("user is unable to search newly added users");
	public static final String UPDATEERROR = System.getProperty("user is unable to update the user details");
	public static final String ADDNEWSERROR = System.getProperty("user is unable to Add news");
	public static final String SEARCHNEWSERROR = System.getProperty("user is unable to search news");
	
	// static - direct cal 
	//classname.variable name
}
