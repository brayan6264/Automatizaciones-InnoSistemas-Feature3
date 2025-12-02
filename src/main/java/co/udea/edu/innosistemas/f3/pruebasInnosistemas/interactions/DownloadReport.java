package co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.utils.WaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.BTN_DOWNLOAD_REPORT;
import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.TXT_FEEDBACK_PROJECT;

public class DownloadReport implements Interaction {
    @Override
    public <T extends Actor> void performAs(T actor) {
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Scroll.to(TXT_FEEDBACK_PROJECT));
        WaitTime.putWaitTimeOf(2000);
        actor.attemptsTo(Click.on(BTN_DOWNLOAD_REPORT));
        WaitTime.putWaitTimeOf(4000);
    }
    public static DownloadReport downloadReport() {
        return Tasks.instrumented(DownloadReport.class);
    }
}
