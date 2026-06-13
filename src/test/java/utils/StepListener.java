package utils;

import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.*;

public class StepListener implements ConcurrentEventListener {

    @Override
    public void setEventPublisher(EventPublisher publisher) {

        publisher.registerHandlerFor(
                TestStepStarted.class,
                this::handleStepStarted
        );

        publisher.registerHandlerFor(
                TestStepFinished.class,
                this::handleStepFinished
        );
    }

    private void handleStepStarted(TestStepStarted event) {

        if (event.getTestStep() instanceof PickleStepTestStep step) {

            String stepText =
                    step.getStep().getKeyword()
                            + step.getStep().getText();

            StepTracker.setCurrentStep(stepText);
        }
    }

    private void handleStepFinished(TestStepFinished event) {

        Result result = event.getResult();

        if (result.getStatus() == Status.FAILED) {

            ErrorTracker.setError(
                    result.getError()
            );
        }
    }
}