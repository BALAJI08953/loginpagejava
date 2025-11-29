import java.util.HashMap;

public class IDandPasswords {

    private HashMap<String, String> loginInfo = new HashMap<>();

    public IDandPasswords() {
        // Add some sample users
        loginInfo.put("demo1", "demo1");
        loginInfo.put("demo2", "demo2");
        loginInfo.put("demo3", "demo3");
        loginInfo.put("demo4", "demo4");
        loginInfo.put("demo5", "demo5");

    
    }

    public HashMap<String, String> getLoginInfo() {
        return loginInfo;
    }
}
