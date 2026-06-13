package utils;

public class ErrorTracker {

    private static final ThreadLocal<Throwable> ERROR =
            new ThreadLocal<>();

    public static void setError(Throwable throwable) {
        ERROR.set(throwable);
    }

    public static Throwable getError() {
        return ERROR.get();
    }

    public static void clear() {
        ERROR.remove();
    }
}