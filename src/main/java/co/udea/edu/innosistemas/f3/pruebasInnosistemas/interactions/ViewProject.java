package co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.utils.WaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.FEEDBACK_PROJECT;

public class ViewProject implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Click.on(FEEDBACK_PROJECT));
        WaitTime.putWaitTimeOf(4000);
    }
    public static ViewProject innoSistemas(){
        return Tasks.instrumented(ViewProject.class);
    }
}
