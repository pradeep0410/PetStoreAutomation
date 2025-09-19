package api.endpoints;

/*
 * Swagger URL --> https://petstore.swagger.io/
 * 
 * CreateUser(POST) : https://petstore.swagger.io/v2/user
 * GetUser(GET) : https://petstore.swagger.io/v2/user/{username}
 * UpdateUser(PUT) : https://petstore.swagger.io/v2/user/{username}
 * DeleteUser(DELETE) : https://petstore.swagger.io/v2/user/{username}
 *  
 */

public class Routes {
	
	public static String base_url = "https://petstore.swagger.io/v2";
	
	//user module
	
	public static String post_url = base_url+"/user";
	public static String get_url = base_url+"/user/{username}";
	public static String update_url = base_url+"/user/{username}";
	public static String delete_url = base_url+"/user/{username}";
	
	//Store module
		//here you will create Store module urls
	
	//Pet module
			//here you will create Pet module urls
	

}
