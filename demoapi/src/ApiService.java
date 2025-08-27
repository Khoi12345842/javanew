import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

class ApiService {
    private final String baseUrl;
    private final int timeoutMs;
    private final int retries;
    private final Map<String, String> defaultHeaders;

    public ApiService(String baseUrl, int timeoutMs, int retries) {
        this.baseUrl = trimTrailingSlash(baseUrl);
        this.timeoutMs = timeoutMs;
        this.retries = Math.max(0, retries);
        Map<String, String> h = new HashMap<>();
        h.put("Accept", "application/json");
        h.put("User-Agent", "DemoApiClient/1.0");
        this.defaultHeaders = Collections.unmodifiableMap(h);
    }

    public String get(String path) throws Exception {
        String p = ensureLeadingSlash(path);
        return RetryPolicy.runWithRetry(() -> requestOnce(p), retries, 200);
    }

    private String requestOnce(String path) throws IOException {
        HttpClientUtil.Response res = HttpClientUtil.get(baseUrl + path, timeoutMs, defaultHeaders);
        if (res.statusCode >= 200 && res.statusCode < 300) {
            return res.body;
        }
        throw new IOException("HTTP " + res.statusCode + " for " + path + ": " + res.body);
    }

    private static String trimTrailingSlash(String s) {
        if (s == null) return "";
        while (s.endsWith("/")) s = s.substring(0, s.length() - 1);
        return s;
    }

    private static String ensureLeadingSlash(String s) {
        if (s == null || s.isBlank()) return "/";
        return s.startsWith("/") ? s : "/" + s;
    }
}

