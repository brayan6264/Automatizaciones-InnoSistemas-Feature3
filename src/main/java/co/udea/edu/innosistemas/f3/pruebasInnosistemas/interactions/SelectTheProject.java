package co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.utils.WaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actions.ScrollTo;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.BTN_VIEW_FEEDBACK;
import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.FEEDBACK_PROJECT;

public class SelectTheProject implements Interaction {
    @Override
    public <T extends Actor> void performAs(T actor) {
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Click.on(FEEDBACK_PROJECT));
        WaitTime.putWaitTimeOf(4000);
        actor.attemptsTo(Scroll.to(BTN_VIEW_FEEDBACK));
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Click.on(BTN_VIEW_FEEDBACK));
        WaitTime.putWaitTimeOf(4000);
    }
    public static SelectTheProject feedbackProject() {
        return Tasks.instrumented(SelectTheProject.class);
    }
}
