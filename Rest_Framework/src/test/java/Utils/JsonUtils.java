package Utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonUtils {

    public static <T> T toPojo(String path, Class<T> tClass) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(new File(path), tClass);
        } catch (Exception e) {
            throw new RuntimeException("Error converting JSON to POJO: " + e.getMessage());
        }
    }
}
