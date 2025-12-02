package co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions.SendResponse;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class SendTheComment implements Task {
    private static String comment;
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(SendResponse.withComment(comment));
    }
    public static SendTheComment asStudent(String comment){
        SendTheComment.comment = comment;
        return Tasks.instrumented(SendTheComment.class);
    }
}
