package api.endpoints;


/*
 *                                pet or store or user
 * https://petstore.swagger.io/v2/user/{username}
 * <-------baseUrl--------------><---endPoint--->
 * 
 * POST https://petstore.swagger.io/v2/user
 * GET https://petstore.swagger.io/v2/user/{username}
 * PUT https://petstore.swagger.io/v2/user/{username}
 * DELETE https://petstore.swagger.io/v2/user/{username}
 */

public class Routes {

	public static String base_url="https://petstore.swagger.io/v2";

	//user model
	public static String post_url=base_url+"/user";
	public static String get_url=base_url+"/user/{username}";
	public static String put_url=base_url+"/user/{username}";
	public static String delete_url=base_url+"/user/{username}";
	
	
	//pet model
	
	
	//here we will create pet module urls
	
	
	
	//store model
	
	//here we will create store module urls
	
}
