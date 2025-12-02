package co.udea.edu.innosistemas.f3.pruebasInnosistemas.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ValidateLogin implements Question<String> {
    private static Target target;
    @Override
    public String answeredBy(Actor actor) {
        WebElementFacade element = target.resolveFor(actor);
        element.waitUntilVisible();
        return element.getText().trim();
    }
    public static ValidateLogin asStudent(Target target) {
        ValidateLogin.target = target;
        return new ValidateLogin();
    }
}