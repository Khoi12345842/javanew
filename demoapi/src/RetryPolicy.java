import java.util.concurrent.Callable;

class RetryPolicy {
    public static <T> T runWithRetry(Callable<T> task, int maxRetries, long baseDelayMs) throws Exception {
        int attempt = 0;
        Exception last = null;
        while (attempt <= maxRetries) {
            try {
                return task.call();
            } catch (Exception e) {
                last = e;
                if (attempt == maxRetries) break;
                long sleep = baseDelayMs * (1L << attempt); // backoff lũy thừa
                try {
                    Thread.sleep(Math.min(sleep, 2000)); // giới hạn tối đa 2s giữa các lần thử
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw e;
                }
                attempt++;
            }
        }
        throw last;
    }
}

