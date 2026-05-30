package api.endpoints;


public class Roots {

    // Base URL
    public static String base_url = "https://petstore.swagger.io/v2";
    
    // User Model Endpoints
    public static String post_url = base_url + "/user";
    public static String get_url = base_url + "/user/{username}";
    public static String update_url = base_url + "/user/{username}";
    public static String delete_url = base_url + "/user/{username}";
    
    // Store Model Endpoints (For future implementation)
    // public static String store_post_url = base_url + "/store/order";
    
    // Pet Model Endpoints (For future implementation)
    // public static String pet_post_url = base_url + "/pet";
}
