package co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import static co.udea.edu.innosistemas.f3.pruebasInnosistemas.userinterfaces.InnoSistemasPage.FAIL_LOGIN_TXT;

public class ValidateFailLogin implements Question<String> {
    @Override
    public String answeredBy(Actor actor) {
        WebElementFacade element = FAIL_LOGIN_TXT.resolveFor(actor);
        element.waitUntilVisible();
        return element.getText().trim();
    }
    public static ValidateFailLogin asStudent() {
        return new ValidateFailLogin();
    }
}