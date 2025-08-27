class JsonUtils {
    // Pretty-print JSON đơn giản (không phụ thuộc thư viện). Không xử lý hết mọi trường hợp edge.
    public static String pretty(String json) {
        if (json == null || json.isBlank()) return json;
        StringBuilder sb = new StringBuilder();
        int indent = 0;
        boolean inString = false;
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '"') {
                sb.append(c);
                // kiểm tra escape trước đó
                int backslash = 0;
                for (int j = i - 1; j >= 0 && json.charAt(j) == '\\'; j--) backslash++;
                if (backslash % 2 == 0) inString = !inString;
            } else if (!inString) {
                switch (c) {
                    case '{':
                    case '[':
                        sb.append(c).append('\n');
                        indent++;
                        appendIndent(sb, indent);
                        break;
                    case '}':
                    case ']':
                        sb.append('\n');
                        indent = Math.max(0, indent - 1);
                        appendIndent(sb, indent);
                        sb.append(c);
                        break;
                    case ',':
                        sb.append(c).append('\n');
                        appendIndent(sb, indent);
                        break;
                    case ':':
                        sb.append(": ");
                        break;
                    default:
                        if (!Character.isWhitespace(c)) sb.append(c);
                        break;
                }
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private static void appendIndent(StringBuilder sb, int indent) {
        for (int i = 0; i < indent; i++) sb.append("  ");
    }
}

