package utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;

public class DataProviderUtils {

    public static Object[][] getJsonDataToMap(String resourceName) throws IOException {
        String jsonContent = TestResources.readJson(resourceName);

        Type type = new TypeToken<List<HashMap<String, String>>>() {}.getType();
        List<HashMap<String, String>> list = new Gson().fromJson(jsonContent, type);

        Object[][] table = new Object[list.size()][1];
        for (int i=0; i<list.size(); i++){
            table[i][0] = list.get(i);
        }
        return table;

    }
}
