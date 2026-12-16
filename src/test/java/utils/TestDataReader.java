package utils;

import models.*;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TestDataReader {
    public final String TEST_DATA_PATH = JsonUtils.RESOURCES_PATH + "testdata/";
    private final String USER_DATA_FILE_PATH = TEST_DATA_PATH + "userData.json";

    public UserData getUserData() {
        return JsonUtils.deserializeJson(USER_DATA_FILE_PATH, UserData.class);
    }

}
