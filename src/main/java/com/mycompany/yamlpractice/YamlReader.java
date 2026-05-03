package com.mycompany.yamlpractice;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class YamlReader {

    private static final ObjectMapper mapper = new ObjectMapper(new YAMLFactory());

    // хардкод но у меня не получилось положить в ресурсы проекта :(
    private static final String ABSOLUTE_FILE_PATH =
            "/Users/olyakulagina/NetBeansProjects/YamlPractice/dancers.yml";

    public static List<Dancer> readDancers() {
        List<Dancer> dancers = new ArrayList<>();

        try {
            System.out.println("Загрузка данных из YAML...");

            File file = new File(ABSOLUTE_FILE_PATH);
            if (!file.exists()) {
                System.err.println("Файл не найден по пути: " + ABSOLUTE_FILE_PATH);
                return dancers;
            }

            try (InputStream inputStream = new FileInputStream(file)) {
                Map<String, List<Dancer>> data = mapper.readValue(
                        inputStream,
                        new TypeReference<Map<String, List<Dancer>>>() {}
                );

                if (data != null && data.containsKey("dancers")) {
                    dancers = data.get("dancers");
                }
            }

            System.out.println("Загружено танцоров: " + dancers.size());

        } catch (Exception e) {
            System.err.println("Ошибка при чтении YAML: " + e.getMessage());
            e.printStackTrace();
        }

        return dancers;
    }
}