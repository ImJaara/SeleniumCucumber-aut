package utils;

public class StepTracker {

    private static final ThreadLocal<String> CURRENT_STEP =
            new ThreadLocal<>();

    public static void setCurrentStep(String step) {
        CURRENT_STEP.set(step);
    }

    public static String getCurrentStep() {
        return CURRENT_STEP.get();
    }
}