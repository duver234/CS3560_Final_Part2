package org.example.model;
public final class JsonUtil {
    private JsonUtil() {}
    public static String escape(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\r", "\\r").replace("\n", "\\n");
    }
    public static String field(String json, String name) {
        String needle = "\"" + name + "\"";
        int start = json.indexOf(needle);
        if (start < 0) return "";
        start = json.indexOf(':', start) + 1;
        while (start < json.length() && Character.isWhitespace(json.charAt(start))) start++;
        if (start >= json.length() || json.charAt(start) != '\"') return "";
        start++;
        StringBuilder result = new StringBuilder();
        boolean escaped = false;
        for (int i = start; i < json.length(); i++) {
            char c = json.charAt(i);
            if (escaped) { result.append(c == 'n' ? '\n' : c); escaped = false; }
            else if (c == '\\') escaped = true;
            else if (c == '\"') return result.toString();
            else result.append(c);
        }
        return result.toString();
    }
}
