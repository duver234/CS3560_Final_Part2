package org.example;

import org.example.model.JsonUtil;

public class JsonUtilTest {
    public static void run() {
        String json = "{\"userId\":5,\"bookId\":\"OL1\",\"title\":\"Dune\\nPart Two\"}";
        check("OL1".equals(JsonUtil.field(json, "bookId")), "JSON field is read");
        check("Dune\nPart Two".equals(JsonUtil.field(json, "title")), "escaped newline is read");
        check("".equals(JsonUtil.field(json, "missing")), "missing field is empty");
        check("Dune \\\"quoted\\\"".equals(JsonUtil.escape("Dune \"quoted\"")),
                "JSON values are escaped");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
