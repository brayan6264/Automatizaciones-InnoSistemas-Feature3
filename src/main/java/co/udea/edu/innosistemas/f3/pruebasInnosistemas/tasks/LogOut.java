package co.udea.edu.innosistemas.f3.pruebasInnosistemas.tasks;

import co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions.CloseSession;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class LogOut implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(CloseSession.closeSesion());
    }
    public static LogOut logOut() {
        return Tasks.instrumented(LogOut.class);
    }
}
