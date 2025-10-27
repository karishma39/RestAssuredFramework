package api.endpoints;

import utils.ConfigReader;

public class Routes {
    public static String baseUrl = ConfigReader.get("base.uri");
    //User Module
    public static String postUrl = baseUrl+"user";
    public static String getUrl = baseUrl+"user/{username}";
    public static String updateUrl = baseUrl+"user/{username}";
    public static String deleteUrl = baseUrl+"user/{username}";

}
