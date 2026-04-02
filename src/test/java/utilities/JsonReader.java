package utilities;

import java.io.FileReader;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonReader {
    public static Object[][] getJsonData(String filePath, String arrayName) throws Exception {
        // 1. Initialize Parser and Reader
        JSONParser parser = new JSONParser();
        FileReader reader = new FileReader(filePath);
        
        // 2. Parse file to JSONObject
        Object obj = parser.parse(reader);
        JSONObject jsonObject = (JSONObject) obj;
        
        // 3. Extract the specific data array
        JSONArray dataList = (JSONArray) jsonObject.get(arrayName);
        
        // 4. Convert JSONArray to 2D Object Array for DataProvider
        Object[][] data = new Object[dataList.size()][1];
        for (int i = 0; i < dataList.size(); i++) {
            data[i][0] = dataList.get(i); // Each row contains one JSONObject
        }
        return data;
    }
}

