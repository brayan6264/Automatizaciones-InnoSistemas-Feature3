package co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.LOGIN_TITLE_TXT;

public class ValidateLogOut implements Question<String> {
    @Override
    public String answeredBy(Actor actor) {
        WebElementFacade element = LOGIN_TITLE_TXT.resolveFor(actor);
        element.waitUntilVisible();
        return element.getText().trim();
    }
    public static ValidateLogOut areInLoginPage() {
        return new ValidateLogOut();
    }
}
