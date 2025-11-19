import java.util.HashMap;

public class IDandPasswords {

    private HashMap<String, String> loginInfo = new HashMap<>();

    public IDandPasswords() {
        // Add some sample users
        loginInfo.put("Balaji", "balaji@023");
        loginInfo.put("Mehraj", "mehraj@062");
        loginInfo.put("chiranth", "chiranth@034");
        loginInfo.put("Agmr", "Agmr@2025");
        loginInfo.put("classA", "classA@java");

    
    }

    public HashMap<String, String> getLoginInfo() {
        return loginInfo;
    }
}
