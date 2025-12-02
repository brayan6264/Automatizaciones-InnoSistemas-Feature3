package co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions.ViewProject;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class ViewTheProject implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(ViewProject.innoSistemas());
    }
    public static ViewProject innoSistemas(){
        return Tasks.instrumented(ViewProject.class);
    }
}
