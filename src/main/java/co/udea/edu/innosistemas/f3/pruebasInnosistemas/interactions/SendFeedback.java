package co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.utils.WaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.BTN_SEND_FEEDBACK;
import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.FEEDBACK_TXT_BOX;

public class SendFeedback implements Interaction {
    private static String feedback;
    @Override
    public <T extends Actor> void performAs(T actor) {
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Enter.theValue(feedback).into(FEEDBACK_TXT_BOX));
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Click.on(BTN_SEND_FEEDBACK));
        WaitTime.putWaitTimeOf(4000);
    }
    public static SendFeedback feedback(String feedback) {
        SendFeedback.feedback = feedback;
        return Tasks.instrumented(SendFeedback.class);
    }
}
