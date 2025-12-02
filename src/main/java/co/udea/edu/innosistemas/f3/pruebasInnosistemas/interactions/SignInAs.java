package co.udea.edu.innosistemas.f3.pruebasInnosistemas.interactions;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.models.Person;
import co.udea.edu.innosistemas.f3.pruebasInnosistemas.utils.WaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.*;

public class SignInAs implements Interaction {
    private static String username;
    private static  String password;
    @Override
    public <T extends Actor> void performAs(T actor) {
        //todo activities
        actor.attemptsTo(Enter.theValue(username).into(USERNAME_TEXTBOX));
        WaitTime.putWaitTimeOf(3000);
        actor.attemptsTo(Enter.theValue(password).into(PASSWORD_TEXTBOX));
        WaitTime.putWaitTimeOf(3000);
        actor.attemptsTo(Click.on(BTN_LOGIN));
        WaitTime.putWaitTimeOf(4000);
    }
    public static SignInAs Student(Person student) {
        username = student.Username();
        password = student.password();
        return Tasks.instrumented(SignInAs.class);
    }
    public static SignInAs Teacher(Person teacher) {
        username = teacher.Username();
        password = teacher.password();
        return Tasks.instrumented(SignInAs.class);
    }
}