package com.DemoBlaze.utils.dataReader;

import com.DemoBlaze.utils.logs.LogsManager;
import com.jayway.jsonpath.JsonPath;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class JsonReader {

    private final String TEST_DATA_PATH = "src/test/resources/test-data/";

    String jsonReader;
    String jsonFileName;

    public JsonReader(String jasonFileName) {
        this.jsonFileName = jasonFileName;
        try {
            JSONObject data = (JSONObject) new JSONParser().parse(new FileReader(TEST_DATA_PATH + jsonFileName + ".json"));
            jsonReader = data.toJSONString();
        } catch (Exception e) {
            LogsManager.error("Error while loading json file: ", jasonFileName, e.getMessage());
            jsonReader = "{}";//initialize to an empty json object
        }
    }

    public String getJsonData(String jsonPath) {
        try {
            return JsonPath.read(jsonReader, jsonPath);
        } catch (Exception e) {
            LogsManager.error("Error while getting json data for path: ", jsonPath, e.getMessage());
            return "";
        }
    }
}

