package co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions.SendFeedback;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class SendTheFeedback implements Task {
    private static String feedback;
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(SendFeedback.feedback(feedback));
    }
    public static SendTheFeedback asTeacher(String feedback){
        SendTheFeedback.feedback = feedback;
        return Tasks.instrumented(SendTheFeedback.class);
    }
}
