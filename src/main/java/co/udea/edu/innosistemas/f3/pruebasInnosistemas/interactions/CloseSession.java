package co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.utils.WaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.BTN_LOGOUT;

public class CloseSession implements Interaction {
    @Override
    public <T extends Actor> void performAs(T actor) {
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Click.on(BTN_LOGOUT));
        WaitTime.putWaitTimeOf(2000);
    }
    public static CloseSession closeSesion() {
        return Tasks.instrumented(CloseSession.class);
    }
}
