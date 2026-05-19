//this class takes the website url and checks if the stored etag of that website equals the new etag

public class UpdateChecker {
    static String url = "https://www.google.com/";
    static boolean update = false;
    public String getWebsiteInfo(String url, String lastmodified, boolean update){
        if(url.equals(lastmodified)){

        }
        else{
            update = true;
            lastmodified = url;
        }
        return update;
    }
}
