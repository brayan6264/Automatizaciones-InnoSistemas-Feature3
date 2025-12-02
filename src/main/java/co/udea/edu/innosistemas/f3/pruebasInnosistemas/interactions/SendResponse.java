package co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.utils.WaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.BTN_SEND_RESPONSE;
import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.TXT_BOX_RESPONSE;

public class SendResponse implements Interaction {
    private static String comment;
    @Override
    public <T extends Actor> void performAs(T actor) {
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Enter.theValue(comment).into(TXT_BOX_RESPONSE));
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Click.on(BTN_SEND_RESPONSE));
        WaitTime.putWaitTimeOf(4000);
    }
    public static SendResponse withComment(String comment) {
        SendResponse.comment = comment;
        return Tasks.instrumented(SendResponse.class);
    }
}
