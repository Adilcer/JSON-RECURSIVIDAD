package com.lg.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;


import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class RecorrerJson {

    @SuppressWarnings("unchecked")
    public static void walk(Object node, String indent) {
        if (node instanceof Map<?, ?>) {
            Map<String, Object> map = (Map<String, Object>) node;
            for (Map.Entry<String, Object> e : map.entrySet()) {
                System.out.println(indent + e.getKey() + ":");
                walk(e.getValue(), indent + "  ");
            }
        } else if (node instanceof List<?>) {
            List<Object> list = (List<Object>) node;
            for (int i = 0; i < list.size(); i++) {
                System.out.println(indent + "- Elemento " + (i + 1));
                walk(list.get(i), indent + "  ");
            }
        } else {
            System.out.println(indent + String.valueOf(node));
        }
    }

    public static void main(String[] args) {
        System.out.println(">>> INICIO");
        try {
            // Lee el archivo data.json desde src/main/resources
            InputStream is = RecorrerJson.class.getClassLoader().getResourceAsStream("data.json");
            if (is == null) {
                throw new RuntimeException("No se encontró data.json en src/main/resources");
            }
            String json = new String(is.readAllBytes(), StandardCharsets.UTF_8);

            Object root = new ObjectMapper().readValue(json, new TypeReference<Map<String, Object>>() {});
            walk(root, "");

            System.out.println(">>> FIN");
        } catch (Exception e) {
            System.out.println(">>> ERROR:");
            e.printStackTrace();
        }
    }
}
