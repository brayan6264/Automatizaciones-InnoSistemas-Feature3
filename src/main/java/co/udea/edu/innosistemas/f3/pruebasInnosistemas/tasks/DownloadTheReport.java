package co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions.DownloadReport;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class DownloadTheReport implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(DownloadReport.downloadReport());
    }
    public static DownloadTheReport download() {
        return Tasks.instrumented(DownloadTheReport.class);
    }
}
